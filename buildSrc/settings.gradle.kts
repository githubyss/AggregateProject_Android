dependencyResolutionManagement {
    versionCatalogs {
        // 从根项目的 gradle 目录导入 toml
        create("jvmLibs") { from(files("../gradle/jvm.toml")) }
        create("kotlinLibs") { from(files("../gradle/kotlin.toml")) }
        create("androidLibs") { from(files("../gradle/android.toml")) }
    }
}