package uk.gov.android.platform.compositebuild

import uk.gov.android.platform.compositebuild.versioncatalog.findVersionCatalog

// Name each build after its directory
rootProject.name = settingsDir.name

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }

    versionCatalogs {
        create("libs") {
            from(files(findVersionCatalog()))
        }
    }
}
