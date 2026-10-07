import org.gradle.api.JavaVersion

plugins {
    `java-library`
}

dependencies {
    compileOnly(libs.mineconf)
}

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}