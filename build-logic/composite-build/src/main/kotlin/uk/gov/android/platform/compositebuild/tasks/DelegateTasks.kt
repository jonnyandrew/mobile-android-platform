package uk.gov.android.platform.compositebuild.tasks

import org.gradle.api.Project

fun Project.registerDelegateTask(
    name: String,
    group: String,
) {
    val libraryBuilds = gradle.includedBuilds.filterNot { it.name == "build-logic" }

    tasks.register(name) {
        this.group = group
        description = "Runs $name in every library build."
        dependsOn(libraryBuilds.map { it.task(":$name") })
    }
}
