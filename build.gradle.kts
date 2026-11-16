import org.gradle.api.plugins.quality.Checkstyle
import com.github.spotbugs.snom.SpotBugsTask

plugins {
    application
    java
    jacoco
    checkstyle
    id("com.github.spotbugs") version "6.0.18"
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(18)
    }
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport)
}
checkstyle {
    toolVersion = "10.17.0"
    configFile = file("config/checkstyle/checkstyle.xml")
}
tasks.withType<Checkstyle>().configureEach {
    ignoreFailures = true

    reports {
        xml.required.set(true)
        html.required.set(true)
    }
}

spotbugs{
    ignoreFailures.set(true)
}

tasks.withType<SpotBugsTask>().configureEach {
    reports.create("html") {
        required.set(true)
    }
}

jacoco {
    toolVersion = "0.8.12"
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)

    reports {
        html.required.set(true)
        xml.required.set(true)
        csv.required.set(false)
    }
}

application {
    mainClass.set("org.example.App")
}