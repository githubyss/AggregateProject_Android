import com.android.build.api.dsl.BuildFeatures
import com.android.build.gradle.BaseExtension
import com.android.build.gradle.api.AndroidSourceSet
import com.android.build.gradle.internal.dsl.BuildType
import com.android.build.gradle.internal.dsl.DefaultConfig
import com.android.build.gradle.internal.dsl.ProductFlavor
import org.gradle.api.Project

fun Project.info() : String = """
    Project(
        class : ${this::class},
        name : ${this.name},
        path : ${this.path}, 
        projectDir : ${this.projectDir},
        buildFile : ${this.buildFile},
        buildDir : ${this.buildDir}, 
        group : ${this.group}, 
        version : ${this.version}, 
        parent : ${this.parent?.name ?: "null"},
        childProjects : ${this.childProjects.keys.joinToString(", ")},
        properties : ${this.properties.keys.joinToString(", ")}, 
        tasks : ${this.tasks.joinToString(", ") { it.name }},
        tasks : ${this.tasks.names.joinToString(", ")}, 
        extensions : ${this.extensions.extensionsSchema.joinToString(", ") { it.name }}, 
        configurations : ${this.configurations.names.joinToString(", ")}, 
        repositories : ${this.repositories.joinToString(", ")}, 
        dependencies : ${this.dependencies},
    )"""

fun BaseExtension.info() = """
    BaseExtension(
        class : ${this::class},
        compileSdkVersion : ${this.compileSdkVersion}, 
        buildToolsVersion : ${this.buildToolsVersion}, 
        defaultConfig : ${this.defaultConfig.info()}, 
        buildTypes : ${this.buildTypes.joinToString(", ") { it.info() }},
        buildFeatures : ${this.buildFeatures.info()},
        flavorDimensions : ${this.flavorDimensionList.joinToString(", ")}, 
        productFlavors : ${this.productFlavors.joinToString(", ") { it.info() }}, 
        sourceSets : ${this.sourceSets.joinToString(", ")},
    )"""

fun DefaultConfig.info() = """
            DefaultConfig(
                class : ${this::class},
                applicationId : ${this.applicationId}, 
                minSdk : ${this.minSdk}, 
                targetSdk : ${this.targetSdk}, 
                versionCode : ${this.versionCode}, 
                versionName : ${this.versionName},
                manifestPlaceholders : ${this.manifestPlaceholders},
            )"""

fun BuildType.info() = """
            BuildType(
                class : ${this::class},
                name : ${this.name}, 
                isDebuggable : ${this.isDebuggable}, 
                applicationIdSuffix : ${this.applicationIdSuffix}, 
                versionNameSuffix : ${this.versionNameSuffix},
                isMinifyEnabled : ${this.isMinifyEnabled}, 
                isShrinkResources : ${this.isShrinkResources},
            )"""

fun BuildFeatures.info() = """
            BuildFeatures(
                class : ${this::class},
                aidl : ${this.aidl}, 
                buildConfig : ${this.buildConfig}, 
                renderScript : ${this.renderScript}, 
                resValues : ${this.resValues}, 
                shaders : ${this.shaders}, 
                viewBinding : ${this.viewBinding}, 
                compose : ${this.compose},
            )"""

fun ProductFlavor.info() = """
            ProductFlavor(
                class : ${this::class},
                name : ${this.name}, 
                dimension : ${this.dimension}, 
                applicationId : ${this.applicationId}, 
                versionCode : ${this.versionCode}, 
                versionName : ${this.versionName},
                versionNameSuffix : ${this.versionNameSuffix}, 
                manifestPlaceholders : ${this.manifestPlaceholders},
            )"""

// fun AndroidSourceSet.info() = """
//     AndroidSourceSet(
//         class : ${this::class},
//         name : ${this.name},
//         java : ${this.java.srcDirs.joinToString(", ")},
//         res : ${this.res.srcDirs.joinToString(", ")},
//         manifest : ${this.manifest.srcFile},
//         jniLibs : ${this.jniLibs.srcDirs.joinToString(", ")},
//     )
// """