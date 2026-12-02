// IRIS Music Haptics Core —— 纯 Kotlin/JVM 音乐触感节拍检测，不依赖 Android。
// Apache-2.0，见 LICENSE。
plugins {
    kotlin("jvm") version "1.9.24"
    `maven-publish`
}

group = "io.github.wwrj3321"
version = "0.1.0"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
    withSourcesJar()
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "iris-music-haptics-core"
            from(components["java"])
        }
    }
}
