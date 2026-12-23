package uk.gov.android.platform.compositebuild.tasks

import org.gradle.api.Project

internal fun Project.registerBaseTasks() = listOf(
    "assemble",
    "check",
    "build",
    "clean",
).forEach { taskName ->
    tasks.named(taskName) {
        dependsOn(gradle.includedBuilds.map { it.task(":$taskName") })
    }
}

