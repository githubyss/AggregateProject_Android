import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// build.gradle.kts (根项目)
// Top-level build file where you can add configuration options common to all sub-projects/modules.

/**
 * 在根项目的 build.gradle.kts 中，搭建一个插件版本管理平台
 * apply false 告诉Gradle：“我在这里声明这个插件和它的版本，但不要立即应用到当前项目（即根项目）。”
 */
plugins {
    // 应用内置的 kotlin-dsl 插件，以改善 .kts 文件的 IDE 支持
    `kotlin-dsl` // 关键：使用反引号，不写版本号

    /**
     * 通过 TOML 集中管理插件版本
     * 这些插件会被应用到所有子项目
     *
     * 在这里声明插件版本后，在子项目中就不需要再声明一次了
     * 子项目中有两种方式应用插件：
     *
     * 方式一：直接使用插件 ID 来应用插件，例如：
     * - Kotlin Gradle 插件
     * id("org.jetbrains.kotlin.jvm")
     * id("org.jetbrains.kotlin.kapt")
     * id("org.jetbrains.kotlin.plugin.serialization")
     * id("org.jetbrains.kotlin.android")
     * id("org.jetbrains.kotlin.plugin.parcelize")
     * - Android Gradle 插件
     * id("com.android.application")
     * id("com.android.library")
     * Gradle 会自动解析到这里 plugins 中声明的版本。
     *
     * 方式二：使用别名来应用插件，例如：
     * alias(kotlinLibs.plugins.kotlin.jvm)
     * alias(kotlinLibs.plugins.kotlin.android)
     * alias(androidLibs.plugins.android.application)
     *
     * 重要！！：如果在 buildSrc 的 build.gradle.kts 中已经添加了对这些插件的编译时依赖，那么在这里就不需要再添加对这些插件的依赖了，因为 buildSrc 插件已经包含了对这些插件的编译时依赖。
     */

    // 声明插件版本号，但先不使用
    // Android 应用插件
    // alias(kotlinLibs.plugins.kotlin.android) apply false

    // alias(androidLibs.plugins.android.application) apply false
    // alias(androidLibs.plugins.android.library) apply false

    // Kotlin 应用插件
    // alias(kotlinLibs.plugins.kotlin.jvm) apply false
    // alias(kotlinLibs.plugins.kotlin.kapt) apply false

    // Kotlin Compose 应用插件
    alias(kotlinLibs.plugins.kotlin.compose) apply false

    // Kotlin ksp 应用插件
    alias(kotlinLibs.plugins.kotlin.ksp) apply false

    // hilt 应用插件
    alias(androidLibs.plugins.hilt.android) apply false

    // ARouter 应用插件。官方插件版本，不支持 AGP 8.x。
    // alias(androidLibs.plugins.alibaba.arouter.register) apply false

    // ARouter 应用插件。社区维护的版本，支持 AGP 8.x。
    alias(androidLibs.plugins.bsding.arouter.register) apply false
}

// 配置所有子项目的通用设置
// 在 subprojects 块内，需要先确保 Kotlin 插件已应用
subprojects {
    // 配置公共仓库（Gradle 7+ 推荐在 settings.gradle.kts 中统一管理，但这里也可用）
    // repositories {
    //     mavenCentral()
    //     google()
    // }

    // 配置公共依赖
    // dependencies {
    //     implementation(kotlinLibs.bundles.kotlin.common)
    // }

    // 4. 配置公共编译选项
    tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile>().configureEach {
        compilerOptions {
            jvmTarget = JvmTarget.fromTarget(jvmLibs.versions.jvmTarget.get())
        }
    }
    // // 方式 A：如果确定所有子项目都应用了 Kotlin 插件，可以直接配置 kotlin 扩展
    // kotlin {
    //     // 扩展级别配置
    //     compilerOptions {
    //         // 使用类型安全的枚举
    //         // jvmTarget = JvmTarget.JVM_17
    //         // 或者使用类型安全的 JvmTarget.fromTarget("17") 来设置 JVM 目标
    //         jvmTarget.set(JvmTarget.fromTarget(jvmLibs.versions.jvmTarget.get()))
    //         // 如果你之前还配置了其他 kotlinOptions，也需要相应迁移
    //         // 例如：apiVersion.set(KotlinVersion.KOTLIN_1_9)
    //     }
    // }

    // 方式 B：更安全的方式，在插件应用后配置
    // // 用于 Kotlin
    // plugins.withId("org.jetbrains.kotlin.jvm") {
    //     configureKotlinOptions()
    // }
    // // 用于 Android
    // plugins.withId("org.jetbrains.kotlin.android") {
    //     configureKotlinOptions()
    // }
    // // 定义一个通用的配置函数
    // fun Project.configureKotlinOptions() {
    //     kotlin {
    //         compilerOptions {
    //             jvmTarget = JvmTarget.fromTarget(jvmLibs.versions.jvmTarget.get()
    //         }
    //     }
    // }

    // 5. 添加自定义任务
    tasks.register("hello") {
        doLast {
            println("Hello from ${project.name}")
        }
    }

    // 配置 Android 项目的通用设置
    afterEvaluate {
        if (plugins.hasPlugin("com.android.application") ||
            plugins.hasPlugin("com.android.library")) {

            extensions.configure<com.android.build.gradle.BaseExtension> {
                // 1. 从版本目录中读取字符串类型的版本变量
                // 2. 使用 .get().toInt() 将其转换为整数并赋值
                compileSdkVersion(androidLibs.versions.compileSdk.get().toInt())

                defaultConfig {
                    // 同样方式设置 minSdk 和 targetSdk
                    minSdk = androidLibs.versions.minSdk.get().toInt()
                    targetSdk = androidLibs.versions.targetSdk.get().toInt()
                    versionCode = 1
                    versionName = "1.0"

                    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                }

                compileOptions {
                    sourceCompatibility = JavaVersion.VERSION_1_8
                    targetCompatibility = JavaVersion.VERSION_1_8
                }

                // kotlinOptions {
                //     jvmTarget = "1.8"
                // }
            }
        }
    }
}

// tasks.register("clean", Delete::class) {
//     delete(rootProject.buildDir)
// }

// 验证 TOML 语法
// tasks.register("validateToml") {
//     doLast {
//         val catalog = the<VersionCatalogsExtension>().named("libs")
//         println("Catalog versions: ${catalog.versionCatalogs}")
//     }
// }