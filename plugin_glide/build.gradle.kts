plugins {
    id("com.android.library")
}

android {
    namespace = "com.github.penfeizhou.animation.glide"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }
    defaultConfig {
        minSdk = 23
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))

    implementation("com.github.bumptech.glide:glide:5.0.10")
    annotationProcessor("com.github.bumptech.glide:compiler:5.0.10")
    api(project(":awebp"))
    api(project(":apng"))
    api(project(":gif"))
    api(project(":avif"))

}

apply(from = rootProject.file("scripts/upload.gradle.kts"))
