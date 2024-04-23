// pluginManagement {
//     repositories {
//         google()
//         mavenCentral()
//         gradlePluginPortal()
//     }
// }
// dependencyResolutionManagement {
//     repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
//     repositories {
//         google()
//         mavenCentral()
//     }
// }

rootProject.name = "Ace"

// val properties = File("${rootDir.absolutePath}/gradle.properties").inputStream().use {
//     java.util.Properties().apply { load(it) }
// }
//
// val launchApp = properties["launchApp"].toString()
// val buildAll = properties["buildAll"].toString()

val launchApp : String by settings
val buildAll : String by settings

println("settings: $settings")
println("settingsDir: $settingsDir")
println("rootProject: $rootProject")
println("rootDir: $rootDir")

println("launchApp: $launchApp")
println("buildAll: $buildAll")


include(":CommonLib")
project(":CommonLib").projectDir = File(settingsDir , "../CommonLib")
include(":CommonRes")
project(":CommonRes").projectDir = File(settingsDir , "../CommonRes")
include(":CommonBase")
project(":CommonBase").projectDir = File(settingsDir , "../CommonBase")
include(":DesignPatternLibrary")
project(":DesignPatternLibrary").projectDir = File(settingsDir , "../DesignPatternLibrary")

if (buildAll.toBoolean()) {
    // include(":app")
    // project(":app").projectDir = File(settingsDir , "../app")
    include(":CommonLifecycle")
    project(":CommonLifecycle").projectDir = File(settingsDir , "../CommonLifecycle")
    include(":CommonKit")
    project(":CommonKit").projectDir = File(settingsDir , "../CommonKit")
    include(":CommonUi")
    project(":CommonUi").projectDir = File(settingsDir , "../CommonUi")
    include(":CommonNet")
    project(":CommonNet").projectDir = File(settingsDir , "../CommonNet")
    include(":DemoKotlinLibrary")
    project(":DemoKotlinLibrary").projectDir = File(settingsDir , "../DemoKotlinLibrary")
    include(":DemoArchitectureLibrary")
    project(":DemoArchitectureLibrary").projectDir = File(settingsDir , "../DemoArchitectureLibrary")
    include(":DemoListLibrary")
    project(":DemoListLibrary").projectDir = File(settingsDir , "../DemoListLibrary")
    include(":AppAutomatic")
    project(":AppAutomatic").projectDir = File(settingsDir , "../AppAutomatic")
    include(":KitAccessibility")
    project(":KitAccessibility").projectDir = File(settingsDir , "../KitAccessibility")
    include(":AppFake")
    project(":AppFake").projectDir = File(settingsDir , "../AppFake")
    include(":AppMorseCode")
    project(":AppMorseCode").projectDir = File(settingsDir , "../AppMorseCode")
    include(":KitMorseCode")
    project(":KitMorseCode").projectDir = File(settingsDir , "../KitMorseCode")
}

if (launchApp == "CommonKit") {
    include(":CommonKit")
    project(":CommonKit").projectDir = File(settingsDir , "../CommonKit")
}

if (launchApp == "CommonUi") {
    include(":CommonUi")
    project(":CommonUi").projectDir = File(settingsDir , "../CommonUi")
    include(":CommonKit")
    project(":CommonKit").projectDir = File(settingsDir , "../CommonKit")
    include(":CommonNet")
    project(":CommonNet").projectDir = File(settingsDir , "../CommonNet")
}

if (launchApp == "CommonNet") {
    include(":CommonNet")
    project(":CommonNet").projectDir = File(settingsDir , "../CommonNet")
    include(":CommonKit")
    project(":CommonKit").projectDir = File(settingsDir , "../CommonKit")
}

if (launchApp == "DemoKotlinLibrary") {
    include(":DemoKotlinLibrary")
    project(":DemoKotlinLibrary").projectDir = File(settingsDir , "../DemoKotlinLibrary")
    include(":CommonKit")
    project(":CommonKit").projectDir = File(settingsDir , "../CommonKit")
}

if (launchApp == "DemoArchitectureLibrary") {
    include(":DemoArchitectureLibrary")
    project(":DemoArchitectureLibrary").projectDir = File(settingsDir , "../DemoArchitectureLibrary")
    include(":CommonKit")
    project(":CommonKit").projectDir = File(settingsDir , "../CommonKit")
}

if (launchApp == "DemoListLibrary") {
    include(":DemoListLibrary")
    project(":DemoListLibrary").projectDir = File(settingsDir , "../DemoListLibrary")
    include(":CommonNet")
    project(":CommonNet").projectDir = File(settingsDir , "../CommonNet")
    include(":CommonUi")
    project(":CommonUi").projectDir = File(settingsDir , "../CommonUi")
    include(":CommonKit")
    project(":CommonKit").projectDir = File(settingsDir , "../CommonKit")
}

if (launchApp == "AppAutomatic") {
    include(":AppAutomatic")
    project(":AppAutomatic").projectDir = File(settingsDir , "../AppAutomatic")
    include(":KitAccessibility")
    project(":KitAccessibility").projectDir = File(settingsDir , "../KitAccessibility")
    include(":CommonUi")
    project(":CommonUi").projectDir = File(settingsDir , "../CommonUi")
    include(":CommonKit")
    project(":CommonKit").projectDir = File(settingsDir , "../CommonKit")
}

if (launchApp == "AppFake") {
    include(":AppFake")
    project(":AppFake").projectDir = File(settingsDir , "../AppFake")
    include(":CommonUi")
    project(":CommonUi").projectDir = File(settingsDir , "../CommonUi")
    include(":CommonKit")
    project(":CommonKit").projectDir = File(settingsDir , "../CommonKit")
}

if (launchApp == "AppMorseCode") {
    include(":AppMorseCode")
    project(":AppMorseCode").projectDir = File(settingsDir , "../AppMorseCode")
    include(":KitMorseCode")
    project(":KitMorseCode").projectDir = File(settingsDir , "../KitMorseCode")
    include(":CommonUi")
    project(":CommonUi").projectDir = File(settingsDir , "../CommonUi")
    include(":CommonKit")
    project(":CommonKit").projectDir = File(settingsDir , "../CommonKit")
}
