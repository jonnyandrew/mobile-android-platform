package uk.gov.android.platform

val mavenGroupId = "uk.gov.android.platform"

rootProject.extra.apply {
    set("buildLogicDir", "../mobile-android-pipelines/buildLogic")
    set("githubRepositoryName", "mobile-android-platform")
    set("mavenGroupId", mavenGroupId)
    set(
        "sonarProperties",
        mapOf(
            "sonar.projectKey" to "mobile-android-${rootProject.name}",
            "sonar.projectName" to "mobile-android-${rootProject.name}",
        ),
    )
}

group = mavenGroupId

listOf(
    "uk.gov.pipelines.kotlin-lib-config",
    "uk.gov.pipelines.ktlint-config",
    "uk.gov.pipelines.detekt-config",
    "uk.gov.pipelines.vale-config",
    "uk.gov.pipelines.sonarqube-root-config",
    "uk.gov.pipelines.sonarqube-module-config",
).forEach {
    project.plugins.apply(it)
}

dependencies {
    "testImplementation"(kotlin("test"))
}
