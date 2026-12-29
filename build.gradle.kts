// Java / Kotlin dependency manifest template for Gradle projects.
// Replace [java-version] and add project plugins and dependencies as needed.

plugins {
    // kotlin("jvm") version "[kotlin-version]"
    java
}

group = "[group-id]"
version = "0.1.0"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of("[java-version]"))
    }
}

dependencies {
    // testImplementation("org.junit.jupiter:junit-jupiter:[version]")
}
