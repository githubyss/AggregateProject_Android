import org.gradle.api.Project

/**
 * 三、直接使用 providers API（更底层，适合复杂场景）
 * 这种方式支持延迟计算、空安全，并且可以直接在 settings 和 build 脚本中一致使用。
 */
fun Project.getBooleanProperty(name : String , defaultValue : Boolean = false) : Boolean = providers.gradleProperty(name).getOrElse(defaultValue.toString()).toBoolean()
fun Project.getStringProperty(name : String , defaultValue : String = "") : String = providers.gradleProperty(name).getOrElse(defaultValue)

fun Project.string() : String = """
    Project(
            name=${this.name}, path=${this.path}, 
            projectDir=${this.projectDir},
            buildFile=${this.buildFile},
            buildDir=${this.buildDir}, 
            group=${this.group}, version=${this.version}, 
            parent=${this.parent?.name ?: "null"}, childProjects=${this.childProjects.keys.joinToString(",")}, 
            properties=${this.properties.keys.joinToString(",")}, 
            tasks=${this.tasks.joinToString(",") { it.name }},
            tasks=${this.tasks.names.joinToString(",")}, 
            extensions=${this.extensions.extensionsSchema.joinToString(",") { it.name }}, 
            configurations=${this.configurations.names.joinToString(",")}, 
            repositories=${this.repositories.joinToString(",")}, 
            dependencies=${this.dependencies}, 
            class=${this::class},
        ) """