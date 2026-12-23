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
