/**
 * 插件采购部 (pluginManagement { repositories })：
 * 负责为 plugins {} 块下载插件本身。
 */
pluginManagement {
    // 作用域1：告诉 Gradle，plugins{} 块里的插件从哪里下载
    repositories {
        gradlePluginPortal() // 默认插件门户（包含大多数插件）：必须！下载 kotlin-dsl、com.android.application 等插件

        google()  // Google的插件（如 Android 插件）：下载 com.android.tools.build:gradle 等Android官方插件
        mavenCentral() // 中央仓库

        // 以下为特殊插件的自定义仓库，必须添加
        // // 阿里云仓库
        // maven(url = "https://maven.aliyun.com/repository/central")
        // maven(url = "https://maven.aliyun.com/repository/public")
        // maven(url = "https://maven.aliyun.com/repository/google")
        // maven(url = "https://maven.aliyun.com/repository/gradle-plugin")
        // maven(url = "https://maven.aliyun.com/repository/apache-snapshots")
        //
        // // Github 托管仓库
        // maven(url = "https://jitpack.io") // GreenDAO等
    }
    // 作用域2：插件版本映射（可选，适用于特殊插件）
    // resolutionStrategy {
    //     eachPlugin {
    //         if (requested.id.id == "com.alibaba.arouter") {
    //             // 告诉 Gradle：com.alibaba.arouter 插件对应 com.alibaba:arouter-register
    //             useModule("com.alibaba:arouter-register:${requested.version}")
    //         }
    //     }
    // }
}

/**
 * 项目代码采购部 (dependencyResolutionManagement { repositories })：
 * 负责为你项目源代码 (implementation, api等) 的依赖提供下载源。
 */
@Suppress("UnstableApiUsage") // 添加这行注解，抑制不稳定API的警告
dependencyResolutionManagement {
    /**
     * 这个设置决定了子模块自己的 build.gradle.kts 里是否还能添加额外仓库，提供了严格的管控。
     * 模式有三种：
     * - 模式一：FAIL_ON_PROJECT_REPOS 严格模式 (推荐用于产品项目)：模块如果尝试添加自己的仓库，构建将【立即失败】。这强制所有依赖都必须来自中央配置的仓库，保障安全与一致。
     * - 模式二：PREFER_PROJECT 优先项目 (默认，但宽松)：模块自己的仓库会覆盖此处的设置，可能导致混乱，不推荐。
     * - 模式三：PREFER_SETTINGS 优先设置 (折衷)：优先使用此处设置的仓库，但允许模块添加额外仓库。
     */
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)

    // 作用域3：统一管理所有模块（:app, :library）的依赖仓库
    repositories {
        // 以下为特殊插件的自定义仓库，必须添加
        // 阿里云仓库
        maven(url = "https://maven.aliyun.com/repository/central")
        maven(url = "https://maven.aliyun.com/repository/public")
        maven(url = "https://maven.aliyun.com/repository/google")
        maven(url = "https://maven.aliyun.com/repository/gradle-plugin")
        maven(url = "https://maven.aliyun.com/repository/apache-snapshots")

        // Github 托管仓库
        maven(url = "https://jitpack.io") // GreenDAO等

        google() // Android 相关依赖
        mavenCentral() // Kotlin 及其他开源库
    }

    versionCatalogs {
        // 创建多个独立的版本目录
        create("jvmLibs") { from(files("gradle/jvm.toml")) }
        create("kotlinLibs") { from(files("gradle/kotlin.toml")) }
        create("androidLibs") { from(files("gradle/android.toml")) }
        create("composeLibs") { from(files("gradle/compose.toml")) }
        create("networkLibs") { from(files("gradle/network.toml")) }
        create("testLibs") { from(files("gradle/test.toml")) }
    }
}


println("=======================================")
println("🚀 工程构建开始-${rootProject.name}")
println("=======================================")


// 工程信息
rootProject.name = "AggregateProject"
println("=======================================")
println("⚙️ 工程信息")
println("rootProject.name: ${rootProject.name}")
println("rootProject.projectDir: ${rootProject.projectDir}")
println("rootDir: ${rootDir}")
println("---------------------------------------")
println("rootProject: ${rootProject.string()}")
// println("rootProject.buildFile: ${rootProject.buildFile}")
println("---------------------------------------")
println("settings: ${settings.string()}")
println("---------------------------------------")
println("settingsDir: $settingsDir")


// 模块目录路径
val moduleDir = "../../Module"
val commonDir = "$moduleDir/Common"
val utilityDir = "$moduleDir/Utility"
val appDir = "$moduleDir/App"
val demoDir = "$moduleDir/Demo"
val emptyDir = "$moduleDir/Empty"
val studyDir = "$moduleDir/Study"
println("=======================================")
println("📁 模块目录路径")
println("moduleDir: $moduleDir")
println("commonDir: $commonDir")
println("utilityDir: $utilityDir")
println("appDir: $appDir")
println("demoDir: $demoDir")
println("studyDir: $studyDir")


// 模块-路径映射表
val modulePathMapping = mapOf(
    // Common
    "CommonLifecycle" to "$commonDir/CommonLifecycle" ,
    "CommonBase" to "$commonDir/CommonBase" ,
    "CommonKit" to "$commonDir/CommonKit" ,
    "CommonNet" to "$commonDir/CommonNet" ,
    "CommonRes" to "$commonDir/CommonRes" ,
    "CommonUi" to "$commonDir/CommonUi" ,
    // Utility
    "UtilityDesignPattern" to "$utilityDir/UtilityDesignPattern" ,
    "UtilityAccessibility" to "$utilityDir/UtilityAccessibility" ,
    "UtilityMorseCode" to "$utilityDir/UtilityMorseCode" ,
    // App
    "AppFake" to "$appDir/AppFake" ,
    "AppAutomatic" to "$appDir/AppAutomatic" ,
    "AppMorseCode" to "$appDir/AppMorseCode" ,
    "AppTempTest" to "$appDir/AppTempTest" ,
    // Demo
    "DemoAndroid" to "$demoDir/DemoAndroid" ,
    "DemoAndroidService" to "$demoDir/DemoAndroidService" ,
    "DemoAidlLibrary" to "$demoDir/DemoAidlLibrary" ,
    "DemoAidlClient" to "$demoDir/DemoAidlClient" ,
    "DemoAidlServer" to "$demoDir/DemoAidlServer" ,
    "DemoArchitecture" to "$demoDir/DemoArchitecture" ,
    // "DemoDesignPattern" to "$demoDir/DemoDesignPattern" ,
    "DemoList" to "$demoDir/DemoList" ,
    "DemoJavaKotlin" to "$demoDir/DemoJavaKotlin" ,
    // Empty
    "EmptyAndroidApplication" to "$emptyDir/EmptyAndroidApplication" ,
    "EmptyAndroidApplicationCompose" to "$emptyDir/EmptyAndroidApplicationCompose" ,
    "EmptyAndroidLibrary" to "$emptyDir/EmptyAndroidLibrary" ,
    "EmptyJvmLibrary" to "$emptyDir/EmptyJvmLibrary" ,
    // Study
    "SourceCodeReview" to "$studyDir/SourceCodeReview" ,
    "CourseAndroid" to "$studyDir/CourseAndroid" ,
)
println("=======================================")
println("🗺️ 模块-路径映射表")
println("modulePathMapping:")
modulePathMapping.forEach { (moduleName , path) ->
    println("  - $moduleName -> $path")
}


// 构建配置
val isBuildAll = getBooleanProperty("isBuildAll")
val isBuildCommon = getBooleanProperty("isBuildCommon")
val isBuildUtility = getBooleanProperty("isBuildUtility")
val isBuildApp = getBooleanProperty("isBuildApp")
val isBuildDemo = getBooleanProperty("isBuildDemo")
val isBuildStudy = getBooleanProperty("isBuildStudy")
val shellApp = getStringProperty("shellApp")
val launchApp = getStringProperty("launchApp")
println("=======================================")
println("🔧 构建配置")
println("isBuildAll: $isBuildAll")
println("isBuildCommon: $isBuildCommon")
println("isBuildUtility: $isBuildUtility")
println("isBuildApp: $isBuildApp")
println("isBuildDemo: $isBuildDemo")
println("isBuildStudy: $isBuildStudy")
println("shellApp: $shellApp")
println("launchApp: $launchApp")


println("=======================================")
println("🧱 基础模块（总是包含）")
includeModules(
    // Common
    "CommonBase" ,
    "CommonKit" ,
    "CommonNet" ,
    "CommonRes" ,
    "CommonUi" ,
    "CommonLifecycle" ,
)

println("=======================================")
println("按条件进行构建")
// 条件包含逻辑
when {
    // 全量构建：优先级最高
    isBuildAll -> {
        println("📦 全量构建模式")
        includeModules(
            moduleNames = arrayOf(
                // Common
                "CommonBase" ,
                "CommonKit" ,
                "CommonNet" ,
                "CommonRes" ,
                "CommonUi" ,
                "CommonLifecycle" ,
                // Utility
                "UtilityDesignPattern" ,
                "UtilityAccessibility" ,
                "UtilityMorseCode" ,
                // App
                "AppFake" ,
                "AppAutomatic" ,
                "AppMorseCode" ,
                "AppTempTest" ,
                // Demo
                "DemoAndroid" ,
                "DemoAndroidService" ,
                "DemoArchitecture" ,
                "DemoAidlLibrary" ,
                "DemoAidlClient" ,
                "DemoAidlServer" ,
                // "DemoDesignPattern" ,
                "DemoList" ,
                "DemoJavaKotlin" ,
                // Empty
                "EmptyAndroidApplication" ,
                "EmptyAndroidApplicationCompose" ,
                "EmptyAndroidLibrary" ,
                "EmptyJvmLibrary" ,
                // Study
                "SourceCodeReview" ,
                "CourseAndroid" ,
            )
        )
    }

    // 模块组构建：优先级次之
    isBuildDemo -> {
        println("🧩 模块组构建模式-Demo组")
        includeModules(
            moduleNames = arrayOf(
                "DemoAndroid" ,
                "DemoAndroidService" ,
                "DemoArchitecture" ,
                "DemoAidlLibrary" ,
                "DemoAidlClient" ,
                "DemoAidlServer" ,
                "DemoList" ,
                "DemoJavaKotlin" ,
            )
        )
    }

    // 单应用构建：优先级最低
    launchApp.isNotBlank() -> {
        println("🎯 单应用构建模式: $launchApp")
        when (launchApp) {
            // Common
            "CommonBase" -> includeModules("CommonBase")
            "CommonKit" -> includeModules("CommonKit")
            "CommonNet" -> includeModules("CommonNet")
            "CommonRes" -> includeModules("CommonRes")
            "CommonUi" -> includeModules("CommonUi")
            "CommonLifecycle" -> includeModules("CommonLifecycle")
            // Utility
            "UtilityDesignPattern" -> includeModules("UtilityDesignPattern")
            "UtilityAccessibility" -> includeModules("UtilityAccessibility")
            "UtilityMorseCode" -> includeModules("UtilityMorseCode")
            // App
            "AppAutomatic" -> includeModules("AppAutomatic" , "UtilityAccessibility" , "UtilityDesignPattern")
            "AppFake" -> includeModules("AppFake")
            "AppMorseCode" -> includeModules("AppMorseCode" , "UtilityMorseCode" , "UtilityDesignPattern")
            "AppTempTest" -> includeModules("AppTempTest")
            // Demo
            "DemoAndroid" -> includeModules("DemoAndroid")
            "DemoAndroidService" -> includeModules("DemoAndroidService")
            "DemoArchitecture" -> includeModules("DemoArchitecture")
            "DemoAidlClient" -> includeModules("DemoAidlClient" , "DemoAidlLibrary")
            "DemoAidlServer" -> includeModules("DemoAidlServer" , "DemoAidlLibrary")
            // "DemoDesignPattern" -> includeModules("DemoDesignPattern")
            "DemoList" -> includeModules("DemoList")
            "DemoJavaKotlin" -> includeModules("DemoJavaKotlin")
            // Empty
            "EmptyAndroidApplication" -> includeModules("EmptyAndroidApplication")
            "EmptyAndroidApplicationCompose" -> includeModules("EmptyAndroidApplicationCompose")
            "EmptyAndroidLibrary" -> includeModules("EmptyAndroidLibrary")
            "EmptyJvmLibrary" -> includeModules("EmptyJvmLibrary")
            // Study
            "SourceCodeReview" -> includeModules("SourceCodeReview")
            "CourseAndroid" -> includeModules("CourseAndroid")
            else -> println("❌ 未知应用: $launchApp")
        }
    }

    else -> println("ℹ️ 仅构建基础模块")
}

println("=======================================")
println("🏁 工程构建结束-${rootProject.name}")
println("=======================================")


// 读取 gradle.properties

/**
 * 一、Properties 文件方式
 */
// 写法 1：
// val properties = java.util.Properties()
// val propertyFile = file("${rootDir.absolutePath}/gradle.properties")
// val inputStream = propertyFile.inputStream()
// properties.load(inputStream)

// 写法 2：
// val properties = file("gradle.properties").inputStream().use {
//     java.util.Properties().apply { load(it) }
// }

// 写法 3：
// val properties = java.util.Properties().apply {
//     file("gradle.properties").inputStream().use { load(it) }
// }
// val buildAll = properties["buildAll"].toString().toBoolean()
// val launchApp = properties["launchApp"].toString()
// val buildAll = properties.getProperty("buildAll", "false").toBoolean()
// val launchApp = properties.getProperty("launchApp", "")

/**
 * 二、委托方式
 * settings 委托工作原理：
 * Gradle 会自动从以下位置查找属性（按优先级）：
 * 1. 命令行参数：-PlaunchApp=CommonKit
 * 2. gradle.properties 文件
 * 3. local.properties 文件
 * 4. 系统环境变量
 */
// 方式 1：基础用法
// val buildAll by settings
// val launchApp by settings

// 方式 2：带默认值的改进版本
// val buildAll : Boolean = settings.extra["buildAll"]?.toString()?.toBoolean() ?: false
// val launchApp : String = settings.extra["launchApp"]?.toString() ?: ""

// 方式 3：使用扩展函数更优雅
fun Settings.optionalString(name : String , defaultValue : String = "") : String = settings.extra[name]?.toString() ?: defaultValue
fun Settings.optionalBoolean(name : String , defaultValue : Boolean = false) : Boolean = settings.extra[name]?.toString()?.toBoolean() ?: defaultValue

/**
 * 三、直接使用 providers API（更底层，适合复杂场景）
 * 这种方式支持延迟计算、空安全，并且可以直接在 settings 和 build 脚本中一致使用。
 */
fun Settings.getBooleanProperty(name : String , defaultValue : Boolean = false) : Boolean = providers.gradleProperty(name).getOrElse(defaultValue.toString()).toBoolean()
fun Settings.getStringProperty(name : String , defaultValue : String = "") : String = providers.gradleProperty(name).getOrElse(defaultValue)


/**
 * 按需包含模块的函数
 * 最终结果示例：
 *     include(":CommonBase")
 *     project(":CommonBase").projectDir = File(settingsDir , "../../Module/Common/CommonBase")
 */
fun includeModules(vararg moduleNames : String) {
    println("开始包含模块:")
    moduleNames.forEach { moduleName ->
        val path = modulePathMapping[moduleName]
        print("moduleName: $moduleName, path: $path")
        if (path != null) {
            // 设置包含模块
            include(":$moduleName")

            // 设置项目路径
            /**
             * 方式一：
             * file(path)
             * 解析方式：
             * - 基于 当前工作目录（Current Working Directory, CWD）
             * - 取决于执行 Gradle 命令的位置
             * - 不确定的，容易出错
             */
            project(":$moduleName").projectDir = file(path).also {
                println("📁file(path): ${it.absolutePath}")
            }

            /**
             * 方式二：
             * File(settingsDir, path)（推荐）
             * 解析方式：
             * - 基于 settings.gradle.kts 文件所在目录（settingsDir）
             * - 稳定的，不依赖执行位置
             * - Gradle 推荐的可靠方式
             */
            // project(":$moduleName").projectDir = File(settingsDir , path).also {
            //     println("📁 File(settingsDir, path): ${it.absolutePath}")
            // }

        }
    }

    println("模块包含结果:")
    moduleNames.forEach { moduleName ->
        println("include(\":$moduleName\")  project(\":$moduleName\").projectDir = File(settingsDir , \"${modulePathMapping[moduleName]}\")")
    }
}

fun ProjectDescriptor.string() : String = """
    ProjectDescriptor(
        class=${this::class},
        name=${this.name}, path=${this.path},
        projectDir=${this.projectDir}, 
        buildFile=${this.buildFile}, 
        parent=${this.parent?.name},
        children=[${this.children.joinToString { it.name }}],
    ) 
""".trimIndent()

fun Settings.string() : String = """
    Settings(
        class=${this::class},
        rootProject=${this.rootProject.name}, 
        rootDir=${this.rootDir}, 
        settingsDir=${this.settingsDir}, 
        extra=${this.extra}, 
    ) 
""".trimIndent()