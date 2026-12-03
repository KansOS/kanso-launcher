plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.serialization)
}

kotlin { jvmToolchain(11) }

dependencies {
    testImplementation(libs.junit)
    implementation(libs.kotlinx.serialization.json)
}
