/**
 * 安全配置仅适用于 Android Application 模块的 DSL 扩展。
 *
 * 该 DSL 提供了一种方式，在模块脚本中声明那些仅在模块作为独立应用运行时
 * （即模块被设置为 `launchApp`）才应生效的配置，例如 `applicationId`、
 * `applicationIdSuffix`、`versionCode` 等。
 *
 * 当模块作为库被其他模块依赖时（`isLaunchApp = false`），这些配置会被自动跳过，
 * 不会引起编译错误，也不会污染库的构建。
 *
 * 使用前提：
 * - 必须在自定义插件 `ModulePlugin` 中已注入 `isLaunchApp` 到 `project.extra`。
 * - 模块必须应用 `com.android.application` 或 `com.android.library` 插件（由插件动态应用）。
 * - 该 DSL 应在模块的 `android` 块内部通过 `applicationOnly(project) { ... }` 调用。
 *
 * 示例用法：
 * ```
 * android {
 *     namespace = "com.example.app"
 *     compileSdk = 34
 *
 *     defaultConfig {
 *         minSdk = 21
 *     }
 *
 *     productFlavors {
 *         create("dev") { dimension = "environment" }
 *         create("prod") { dimension = "environment" }
 *     }
 *
 *     buildTypes {
 *         release { isMinifyEnabled = false }
 *         debug { }
 *     }
 *
 *     // 安全配置 application-only 属性
 *     applicationOnly(project) {
 *         defaultConfig {
 *             applicationId = "com.example.app"
 *             versionCode = 1
 *             versionName = "1.0"
 *         }
 *         productFlavors {
 *             flavor("dev") {
 *                 applicationId = "com.example.app.dev"
 *                 versionNameSuffix = "-dev"
 *             }
 *             flavor("prod") {
 *                 applicationId = "com.example.app"
 *             }
 *         }
 *         buildTypes {
 *             debug {
 *                 applicationIdSuffix = ".debug"
 *                 versionNameSuffix = "-debug"
 *             }
 *         }
 *     }
 * }
 * ```
 */

package com.githubyss.buildsrc.dsl

import com.android.build.api.dsl.BuildFeatures
import com.android.build.gradle.BaseExtension
import com.android.build.gradle.internal.dsl.BuildType
import com.android.build.gradle.internal.dsl.DefaultConfig
import com.android.build.gradle.internal.dsl.ProductFlavor
import org.gradle.api.Project
import org.gradle.kotlin.dsl.*

/**
 * 为 Android 扩展 `BaseExtension` 添加一个扩展函数，使得可以在 `android` 块内使用
 * `applicationOnly(project) { ... }` 语法。
 *
 * @param project 当前模块的 Project 对象，用于传递到 [ApplicationOnlyScope]。
 * @param block 接收者为 [ApplicationOnlyScope] 的 lambda，在其中进行安全配置。
 */
fun BaseExtension.applicationOnly(project : Project , block : ApplicationOnlyScope.() -> Unit) {
    ApplicationOnlyScope(project , this).block()
}

/**
 * 顶层作用域，对应 `android.applicationOnly(project) { ... }` 块。
 * 安全配置 application-only 属性的 DSL 入口。
 * 当且仅当 isLaunchApp = true 时，内部的设置才会实际生效。
 *
 * @property project 当前模块的 Project 对象，用于读取 `isLaunchApp` 标志。
 * @property androidExt Android 扩展对象，用于访问 `defaultConfig`、`buildTypes`、`productFlavors`。
 */
class ApplicationOnlyScope(private val project : Project , private val androidExt : BaseExtension) {

    /**
     * 从 `project.extra` 中读取 `isLaunchApp` 标志。
     * 该标志由自定义插件 `ModulePlugin` 在应用时注入。
     */
    private fun isLaunchApp() = project.extra["isLaunchApp"] as Boolean

    /**
     * 配置 `defaultConfig` 块，仅在独立运行时生效。
     *
     * @param block 接收者为 `DefaultConfig` 的 lambda，在其中可设置 `applicationId`、`versionCode`、`versionName` 等属性。
     */
    fun defaultConfig(block : DefaultConfig.() -> Unit) {
        if (isLaunchApp()) {
            androidExt.defaultConfig.block()
        }
    }

    /**
     * 配置 `buildFeatures` 块，仅在独立运行时生效。
     *
     * @param block 接收者为 `BuildFeatures` 的 lambda，在其中可启用或禁用 `buildConfig`、`dataBinding`、`compose` 等功能。
     */
    fun buildFeatures(block : BuildFeatures.() -> Unit) {
        if (isLaunchApp()) {
            androidExt.buildFeatures.block()
        }
    }

    /**
     * 配置 `buildTypes` 块，仅在独立运行时生效。
     *
     * 内部通过 [BuildTypeScope] 提供按构建类型名称（如 `debug`、`release`）的 DSL。
     *
     * @param block 接收者为 [BuildTypeScope] 的 lambda。
     */
    fun buildTypes(block : BuildTypeScope.() -> Unit) {
        if (isLaunchApp()) {
            BuildTypeScope().block()
        }
    }

    /**
     * 配置 `productFlavors` 块，仅在独立运行时生效。
     *
     * 内部通过 [ProductFlavorScope] 提供按风味名称的 DSL。
     *
     * @param block 接收者为 [ProductFlavorScope] 的 lambda。
     */
    fun productFlavors(block : ProductFlavorScope.() -> Unit) {
        if (isLaunchApp()) {
            ProductFlavorScope().block()
        }
    }

    /**
     * 内部作用域，用于配置 `buildTypes` 中的具体构建类型。
     *
     * 提供 `debug`、`release` 等方法，每个方法接受一个接收者为 `BuildType` 的 lambda，
     * 在该 lambda 中可以设置 `applicationIdSuffix`、`versionNameSuffix` 等属性。
     */
    inner class BuildTypeScope {
        /**
         * 配置 `debug` 构建类型。
         * @param block 接收者为 `BuildType` 的 lambda。
         */
        fun debug(block : BuildType.() -> Unit) {
            androidExt.buildTypes.getByName("debug").block()
        }

        /**
         * 配置 `release` 构建类型。
         * @param block 接收者为 `BuildType` 的 lambda。
         */
        fun release(block : BuildType.() -> Unit) {
            androidExt.buildTypes.getByName("release").block()
        }
        // 可以按需添加其他构建类型
    }

    /**
     * 内部作用域，用于配置 `productFlavors` 中的具体风味。
     *
     * 提供 `flavor` 方法，通过名称指定要配置的风味。
     */
    inner class ProductFlavorScope {
        /**
         * 配置指定名称的风味。
         * @param flavorName 风味名称，必须与 `productFlavors` 块中创建的名称一致。
         * @param block 接收者为 `ProductFlavor` 的 lambda，在其中可设置 `applicationId`、`versionNameSuffix` 等属性。
         */
        fun flavor(flavorName : String , block : ProductFlavor.() -> Unit) {
            androidExt.productFlavors.getByName(flavorName).block()
        }
    }
}