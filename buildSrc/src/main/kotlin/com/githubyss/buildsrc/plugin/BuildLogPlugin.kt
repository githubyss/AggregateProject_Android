package com.githubyss.buildsrc.plugin

import com.android.build.gradle.BaseExtension
import org.gradle.BuildResult
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.*
import info

/**
 * 构建日志插件，用于在项目评估前后及构建完成时打印统一格式的日志。
 *
 * 功能：
 * - 配置开始前打印模块名称
 * - 配置完成后打印模块基本信息及（如果是 Android 模块）详细配置参数
 * - 整个构建完成后打印结果
 *
 * 启用方式：在 gradle.properties 中设置 `enableBuildLog=true`。
 *
 * 用法：在模块或根项目的 build.gradle.kts 中应用插件：
 * ```
 * plugins {
 *     id("com.githubyss.build-log-plugin")
 * }
 * ```
 */
class BuildLogPlugin : Plugin<Project> {
    override fun apply(project : Project) {
        // 检查是否启用日志（从项目属性读取，默认为 false）
        val enabled = (project.findProperty("enableBuildLog") as? String)?.toBoolean() ?: false
        if (!enabled) return

        // 注册项目评估前的监听（配置开始）
        // 项目配置开始前
        project.beforeEvaluate {
            printBeforeEvaluate(project)
        }

        // 注册项目评估后的监听（配置完成）
        // 项目配置完成后
        project.afterEvaluate {
            printAfterEvaluate(project)
        }

        // 只在根项目注册构建完成监听，避免重复
        // 整个构建完成时（只在根项目执行一次）
        if (project == project.rootProject) {
            // project.gradle.buildFinished { result ->
            //     printFinish(result)
            // }
            // project.gradle.buildFinished(Action { result ->
            //     printFinish(result)
            // })
            // project.gradle.buildFinished { result: BuildResult ->
            //     printFinish(result)
            // }
            project.gradle.buildFinished(::printProjectFinish)
        }
    }

    private fun printBeforeEvaluate(project : Project) {
        println("=======================================")
        println("🚀 模块构建开始 - ${project.name}")
        println("=======================================")

        printInfo(project)
    }

    private fun printInfo(project : Project) {
        println("⚙️ 模块信息")
        println("project.name: ${project.name}")
        println("project.projectDir: ${project.projectDir}")
        println("rootDir: ${project.rootDir}")
        println("---------------------------------------")
        println("project: ${project.info()}")
        println("---------------------------------------")
        // println("rootProject: ${project.rootProject.info()}")
        // println("---------------------------------------")
    }

    private fun printAfterEvaluate(project : Project) {
        printAndroidConfig(project)

        println("=======================================")
        println("🏁 模块构建结束 - ${project.name}")
        println("=======================================")
    }

    /**
     * 打印 Android 模块的详细配置信息
     */
    private fun printAndroidConfig(project : Project) {
        // 尝试获取 Android 扩展
        val androidExt : BaseExtension? = try {
            project.extensions.getByType(BaseExtension::class.java)
        }
        catch (e : Exception) {
            null
        }

        androidExt?.let {
            println("⚙️ Android 配置信息")

            // val isLaunchApp = (project.extra["isLaunchApp"] as Boolean).also { println("isLaunchApp: $it") }
            // if (isLaunchApp) {
            println("androidExt: ${androidExt.info()}")
            // }
            // else {
            //     println("模块作为 library 构建，无独立运行时的 application-only 属性。")
            // }
        }
    }

    private fun printProjectFinish(result : BuildResult) {
        println("=======================================")
        println("🎉 构建完成：${if (result.failure == null) "成功" else "失败 - ${result.failure?.message}"}")
        println("=======================================")
    }
}