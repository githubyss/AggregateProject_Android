// buildSrc/build.gradle.kts
plugins {
    // 必须应用 kotlin-dsl 插件，这样才能写 Kotlin 代码
    `kotlin-dsl`
}

gradlePlugin {
    plugins {
        create("android-conventions") {
            id = "com.example.android-conventions"
            implementationClass = "AndroidConventionPlugin"
        }
    }
}

repositories {
    // 为 buildSrc 自身配置仓库，以便它能下载依赖
    gradlePluginPortal()
    google()
    mavenCentral()
}

// 如果你需要在 buildSrc 的代码中引用 Android Gradle 插件相关的 API，可以添加依赖
// 这不是必须的，但如果你要写 Android 相关的扩展函数，可能需要
dependencies {
    // 注意：这里的版本号应与你项目根目录使用的 AGP 版本一致
    // implementation("com.android.tools.build:gradle:8.13.0")
}