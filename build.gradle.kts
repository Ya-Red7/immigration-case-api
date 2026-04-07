plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktor)
    kotlin("plugin.serialization") version "2.1.0"
}

group = "com"
version = "0.0.1"

application {
    mainClass = "io.ktor.server.netty.EngineMain"
}

kotlin {
    jvmToolchain(17)
}
val ktor_varsion = "3.0.3"
dependencies {
    implementation("io.ktor:ktor-server-content-negotiation-jvm:${ktor_varsion}")
    implementation("io.ktor:ktor-serialization-kotlinx-json-jvm:${ktor_varsion}")
    implementation("io.ktor:ktor-server-netty-jvm:${ktor_varsion}")

    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.netty)
    implementation(libs.logback.classic)
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.config.yaml)
    testImplementation(libs.ktor.server.test.host)
    testImplementation(libs.kotlin.test.junit)
}
