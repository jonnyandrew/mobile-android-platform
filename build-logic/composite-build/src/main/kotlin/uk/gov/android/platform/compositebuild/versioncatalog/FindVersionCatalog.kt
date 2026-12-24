package uk.gov.android.platform.compositebuild.versioncatalog

import org.gradle.api.initialization.Settings

internal fun Settings.findVersionCatalog() =
    generateSequence(settingsDir) { it.parentFile }
        .map { it.resolve("gradle/libs.versions.toml") }
        .first { it.exists() }
