import org.gradle.api.Project

/**
 * 从项目属性中读取属性信息。
 */

/**
 * 读取 isBuildAll 标志（默认为 false）。
 */
val Project.isBuildAll : Boolean
    get() = (findProperty("isBuildAll") as? String)?.toBoolean() ?: false

/**
 * 读取 isComponentBuildEnable 标志（默认为 false），用于控制组件化构建逻辑。
 */
val Project.isComponentBuildEnable : Boolean
    get() = (findProperty("isComponentBuildEnable") as? String)?.toBoolean() ?: false

/**
 * 读取 .allComponents 列表，返回模块名集合。
 */
val Project.allComponents : List<String>
    get() = (findProperty("allComponents") as? String)
        ?.split(",")
        ?.map { it.trim() }
        ?.filter { it.isNotEmpty() } ?: emptyList()

/**
 * 读取 .loadComponents 列表。
 */
val Project.loadComponents : List<String>
    get() = (findProperty("loadComponents") as? String)
        ?.split(",")
        ?.map { it.trim() }
        ?.filter { it.isNotEmpty() } ?: emptyList()

/**
 * 读取 .shellApp 的值。
 */
val Project.shellApp : String
    get() = findProperty("shellApp") as? String ?: ""

/**
 * 读取 .launchApp 的值，如果未定义则返回空字符串或默认值。
 */
val Project.launchApp : String
    get() = findProperty("launchApp") as? String ?: ""

/**
 * 判断当前模块是否被指定为独立运行模块。
 * 如果启用了组件化构建，则只有 launchApp 模块被视为独立运行模块；否则，所有在 allComponents 列表中的模块都被视为独立运行模块。
 */
val Project.isLaunchApp : Boolean
    get() = when (isComponentBuildEnable) {
        true -> project.name == launchApp
        false -> project.name in allComponents
    }

// 如果需要，还可以定义扩展函数来动态添加依赖、配置源集等。