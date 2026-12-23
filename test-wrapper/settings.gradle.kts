pluginManagement {
    includeBuild("../build-logic")
    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins {
    id("uk.gov.android.platform.compositebuild.composite-include")
}

file("..").listFiles()!!
    .filter { it.name.startsWith("platform-") }
    .forEach { includeBuild(it.absolutePath) }
