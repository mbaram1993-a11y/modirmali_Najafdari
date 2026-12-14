plugins {
    id("com.android.application")
}

android {
    namespace = "com.modirmali.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.modirmali.app"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.2"
    }
}

dependencies {
    implementation("androidx.activity:activity:1.10.0")
    implementation("androidx.core:core:1.15.0")
    implementation("androidx.webkit:webkit:1.12.1")
}

val unpackPwaAssets by tasks.registering(Copy::class) {
    from(zipTree(rootProject.file("../ModirMali-PWA.zip"))) {
        exclude("README.md")
    }
    into(layout.projectDirectory.dir("src/main/assets"))
}

tasks.named("preBuild").configure {
    dependsOn(unpackPwaAssets)
}
