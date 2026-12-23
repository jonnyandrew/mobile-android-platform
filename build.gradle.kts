import uk.gov.android.platform.compositebuild.tasks.registerDelegateTask

plugins {
    base
    id("uk.gov.android.platform.compositebuild.composite-root")
}


registerDelegateTask("test", group = "verification")
registerDelegateTask("detekt", group = "verification")
registerDelegateTask("ktlintCheck", group = "verification")
registerDelegateTask("ktlintFormat", group = "formatting")