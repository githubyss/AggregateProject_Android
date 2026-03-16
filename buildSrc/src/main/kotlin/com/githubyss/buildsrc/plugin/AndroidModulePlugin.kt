package com.githubyss.buildsrc.plugin

import isLaunchApp
import kotlin.jvm.java
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.*

/**
 * 一个自定义的 Gradle 插件，用于 Android 模块项目。
 * 这个插件会根据项目属性来决定是应用 Android 应用插件还是库插件，并且提供一个 moduleConfig 闭包供模块配置独立运行时的 applicationId 和 versionName 后缀等信息。
 */
class AndroidModulePlugin : Plugin<Project> {
    companion object {
        private const val TAG = "ModulePlugin"
    }

    override fun apply(project : Project) {
        // 1. 读取属性判断是否独立运行
        // 从项目属性中读取 launchApp（在 gradle.properties 中定义）
        val isLaunchApp = project.isLaunchApp.also {
            // println("$TAG >> isLaunchApp: $it")
        }

        // 注入到 extra 供模块脚本使用
        project.extra.set("isLaunchApp" , isLaunchApp)

        // 2. 根据条件应用 Android 插件
        when (isLaunchApp) {
            true -> project.plugins.apply(PluginIds.ANDROID_APPLICATION)
            false -> project.plugins.apply(PluginIds.ANDROID_LIBRARY)
        }

        // 应用通用的 Kotlin 插件
        // project.plugins.apply(PluginIds.KOTLIN_ANDROID)
        // project.plugins.apply(PluginIds.KOTLIN_KAPT)

        /**
         * 注册插件专用的闭包 moduleConfig
         * 可以在模块的 build.gradle.kts 中使用 moduleConfig 来配置独立运行时的 applicationId，例如：
         * moduleConfig {
         *     debugAppId = "com.githubyss.common.kit.debug"
         * }
         */
        // 写法一
        // 3. 注册扩展
        // 可选：注册扩展，让模块可以配置独立运行的 applicationId
        val extension = project.extensions.create("moduleConfig" , AndroidModulePluginExtension::class.java)
        // println("$TAG >> extension: $extension")

        // 4. 在项目评估后，根据扩展配置修改 Android 配置
        // 应用插件后，可以配置一些默认项？或者留给用户配置。
        // 可以添加一个 afterEvaluate 来根据 isLaunchApp 动态设置 applicationId
        project.afterEvaluate {
            // println("$TAG >> extension: $extension")
            if (isLaunchApp) {
                // 需要访问 android 扩展，所以要用 extensions.getByType
                // 获取 Android 扩展对象，通过它可以修改 Android 相关的配置
                val androidExt = project.extensions.getByType(com.android.build.gradle.BaseExtension::class.java)

                // 1. 设置 defaultConfig 的基础 applicationId（如果未通过风味设置）
                // extension.debugAppId?.let { androidExt.defaultConfig.applicationId = it }

                // 2. 设置各风味的 applicationId
                androidExt.productFlavors.configureEach {
                    val flavorName = this.name.also {
                        // println("$TAG >> flavorName: $it, flavorDimension: ${this.dimension}")
                    }
                    extension.flavorAppIds[flavorName]?.let { appId ->
                        /**
                         * 方式一：
                         * 使用 AGP 的内部类 com.android.build.gradle.internal.dsl.ApplicationProductFlavor 和 ApplicationBuildType。
                         * 注意：此处需要将 flavor 转换为 ApplicationProductFlavor 才能设置 applicationId
                         * 实测报错：Unresolved reference: ApplicationProductFlavor
                         */
                        // (this as com.android.build.gradle.internal.dsl.ApplicationProductFlavor).applicationId = it

                        /**
                         * 方式二：
                         * 使用反射来动态设置风味的 applicationId 和后缀，避免依赖内部 API。
                         * 实测报错：java.lang.reflect.InvocationTargetException。
                         */
                        // val setter = this::class.java.methods.find {
                        //     it.name == "setApplicationId" && it.parameterCount == 1 && it.parameterTypes[0] == String::class.java
                        // }
                        // setter?.invoke(this , appId) ?: throw GradleException("Cannot set applicationId for flavor $flavorName")

                        /**
                         * 方式三：
                         * 用 Gradle 提供的 withGroovyBuilder 扩展安全地设置这些属性。
                         * 实测通过，但是报错：It is too late to set applicationId
                         */
                        // this.withGroovyBuilder {
                        //     setProperty("applicationId" , appId)
                        // }
                    }
                }

                // 3. 设置 buildTypes 的后缀
                androidExt.buildTypes.configureEach {
                    val buildType = this.name.also {
                        // println("$TAG >> buildType: $it")
                    }
                    if (buildType == "debug") {
                        extension.debugAppIdSuffix?.let { suffix ->
                            this.withGroovyBuilder {
                                setProperty("applicationIdSuffix" , suffix)
                            }
                        }
                        extension.debugVersionNameSuffix?.let { suffix ->
                            this.withGroovyBuilder {
                                setProperty("versionNameSuffix" , suffix)
                            }
                        }
                    }
                    // 可以为 release 等添加类似逻辑
                }

                // // 应用扩展中配置的值
                // extension.versionCode?.let { androidExt.defaultConfig.versionCode = it }
                // extension.versionName?.let { androidExt.defaultConfig.versionName = it }
                // extension.applicationIdSuffix?.let { androidExt.defaultConfig.applicationIdSuffix = it }
                // extension.versionNameSuffix?.let { androidExt.defaultConfig.versionNameSuffix = it }
            }
        }

        // 写法二
        // // 3. 注册扩展
        // // 可选：注册扩展，让模块可以配置独立运行的 applicationId
        // project.extensions.create("moduleConfig" , ModulePluginExtension::class.java)
        // // 4. 在项目评估后，根据扩展配置修改 Android 配置
        // // 应用插件后，可以配置一些默认项？或者留给用户配置。
        // // 可以添加一个 afterEvaluate 来根据 isLaunchApp 动态设置 applicationId
        // project.afterEvaluate {
        //     if (isLaunchApp) {
        //         // 重新获取我们自定义的扩展实例（其实可以复用外部变量，但这里选择重新获取）
        //         val config = project.extensions.getByType(ModulePluginExtension::class.java)
        //         // 如果用户配置了 debugAppId，则将其设置为 applicationId
        //         config.debugAppId?.let {
        //             // 获取 Android 扩展对象，通过它可以修改 Android 相关的配置
        //             val androidExt = project.extensions.getByType(com.android.build.gradle.BaseExtension::class.java)
        //             androidExt.defaultConfig.applicationId = it
        //         }
        //     }
        // }
    }
}

open class AndroidModulePluginExtension {
    // 用于独立运行时的基础 applicationId（可选）
    var debugAppId : String? = null

    // 按风味名称配置 applicationId
    val flavorAppIds = mutableMapOf<String , String>()
    val flavorAppIdSuffix = mutableMapOf<String , String>()
    val flavorVersionCode = mutableMapOf<String , Int>()
    val flavorVersionName = mutableMapOf<String , String>()

    var versionCode : Int? = null
    var versionName : String? = null

    // 按构建类型配置后缀
    var debugAppIdSuffix : String? = null
    var debugVersionNameSuffix : String? = null

    // 独立运行时的 applicationId 后缀（例如 ".debug"）
    var appIdSuffix : String? = null

    // 独立运行时的 versionName 后缀（例如 "-debug"）
    var versionNameSuffix : String? = null

    override fun toString() : String = """
        ModulePluginExtension(
            class=${this::class},
            debugAppId=$debugAppId, 
            flavorAppIds=$flavorAppIds,
            versionCode=$versionCode, 
            versionName=$versionName, 
            debugAppIdSuffix=$debugAppIdSuffix, 
            debugVersionNameSuffix=$debugVersionNameSuffix, 
            applicationIdSuffix=$appIdSuffix, 
            versionNameSuffix=$versionNameSuffix,
        ) 
    """.trimIndent()
}