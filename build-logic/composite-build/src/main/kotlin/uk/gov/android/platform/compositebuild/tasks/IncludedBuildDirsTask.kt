import org.gradle.api.Project

internal fun Project.registerIncludedBuildDirsTask() = tasks.register("includedBuildDirs") {
    group = "help"
    description = "Prints the directory of each build included in this composite build"

    val includedBuildDirectories = gradle.includedBuilds.map { it.projectDir.absolutePath }.sorted()

    doLast {
        includedBuildDirectories.forEach { println(it) }
    }
}
