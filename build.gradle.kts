val mapStructVersion = "1.6.3"

plugins {
    kotlin("jvm") version "2.1.20"
    kotlin("kapt") version "2.1.20"
}

group = "dev.felipepedrosa"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))

    implementation("org.mapstruct:mapstruct:$mapStructVersion")
    kapt("org.mapstruct:mapstruct-processor:$mapStructVersion")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}