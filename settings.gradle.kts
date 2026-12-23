pluginManagement {
    includeBuild("build-logic")
    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
    }
}

rootProject.name = "platform"

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

// Libraries
file(".").listFiles()!!
    .filter { it.name.startsWith("platform-") }
    .forEach { includeBuild(it.absolutePath) }

// Test wrapper
includeBuild("test-wrapper")

