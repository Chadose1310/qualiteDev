plugins {
    java
    id("org.springframework.boot") version "3.3.5"
    id("io.spring.dependency-management") version "1.1.7"
    id("org.sonarqube") version "4.2.1.3168"
}

group = "net.api"
version = "0.0.1-SNAPSHOT"
description = "Facturify"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

/**
 * ⚠️ Les dépôts sont gérés dans settings.gradle.kts via
 * dependencyResolutionManagement { repositories { mavenCentral() } }.
 */

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.postgresql:postgresql:42.7.2")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
    useJUnitPlatform()
}

// Tâche correcte = sonarqube (pas "sonar")
sonarqube {
    properties {
        property("sonar.projectKey", "factufy")
        property("sonar.projectName", "factufy")
        property("sonar.qualitygate.wait", "true")

        // Pas de couverture pour l’instant
        property("sonar.coverage.exclusions", "src/**")
    }
}
