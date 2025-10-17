plugins {
    // Kotlin Gradle plugin compatible with Gradle 8.7 wrapper
    kotlin("jvm") version "2.0.21"
    id("org.jlleitschuh.gradle.ktlint") version "11.6.1"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    // Kotest for expressive, TDD-friendly tests + property testing
    testImplementation("io.kotest:kotest-runner-junit5:5.9.0")
    testImplementation("io.kotest:kotest-assertions-core:5.9.0")
    testImplementation("io.kotest:kotest-property:5.9.0")
}

tasks.withType<org.gradle.api.tasks.testing.Test>().configureEach {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.SHORT
        showExceptions = true
        showStackTraces = true
    }
}

kotlin {
    jvmToolchain(17)
}

// Ensure code style is validated during `check`/`build`
tasks.named("check") {
    dependsOn("ktlintCheck")
}

application {
    // Demo entrypoint to see algorithms in action
    mainClass.set("ds.samples.MainKt")
}
