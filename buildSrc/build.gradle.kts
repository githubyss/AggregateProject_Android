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

        create("modulePlugin") {
            id = "com.githubyss.android-module-plugin"
            implementationClass = "com.githubyss.buildsrc.plugin.AndroidModulePlugin"
        }

        create("buildLogPlugin") {
            id = "com.githubyss.build-log-plugin"
            implementationClass = "com.githubyss.buildsrc.plugin.BuildLogPlugin"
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
    /**
     * 注意：这里的依赖是为了在 buildSrc 的插件代码中使用 Android Gradle 插件和 Kotlin Gradle 插件的 API
     * 例如，如果你在 AndroidConventionPlugin.kt 中使用了 com.android.build.api.dsl.CommonExtension 或 org.jetbrains.kotlin.gradle.plugin.KotlinBasePluginWrapper 等类，就需要添加这些依赖。
     * 这些依赖不会直接影响到你的应用或库模块，因为它们只在 buildSrc 插件的编译时使用，不会被传递到最终的 APK 或 AAR 中。
     * 也就是说，这些依赖是 buildSrc 插件开发时的编译时依赖，而不是运行时依赖，因此它们不会增加你的应用或库的体积或引入不必要的库。
     * 你可以根据需要选择性地添加这些依赖，如果你的插件代码中没有使用 Android Gradle 插件或 Kotlin Gradle 插件的 API，那么这些依赖就不是必需的。
     * 但是如果你的插件代码中确实使用了这些 API，那么添加这些依赖是必要的，否则你的插件代码将无法编译通过，因为找不到相关的类和接口。
     * 总之，这些依赖是为了支持 buildSrc 插件开发时使用 Android Gradle 插件和 Kotlin Gradle 插件的 API，而不是为了直接影响你的应用或库模块的依赖关系。
     *
     * 重要！！：如果你在这里添加了这些依赖，那么在根工程的 build.gradle.kts 的 plugins 块中就不需要再添加对这些插件的依赖了，因为 buildSrc 插件已经包含了对这些插件的编译时依赖。
     */
    implementation(kotlinLibs.kotlin.gradle.plugin) // 对应 TOML 中的 [plugins] kotlin-jvm、kotlin-kapt、kotlin-serialization、kotlin-android、kotlin-parcelize
    implementation(androidLibs.android.gradle.plugin) // 对应 TOML 中的 [plugins] android-application、android-library、android-dynamic-feature

    // implementation(kotlinLibs.kotlin.ksp.gradle.plugin) // 对应 TOML 中的 [plugins] kotlin-ksp
    // implementation(androidLibs.hilt.android.gradle.plugin) // 对应 TOML 中的 [plugins] hilt-android
}