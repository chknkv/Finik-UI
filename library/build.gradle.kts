import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.KotlinMultiplatform
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.mavenPublish)
}

group = "io.github.chknkv"
version = "0.3.0-SNAPSHOT"

kotlin {
    android {
        namespace = "io.github.chknkv.finik.ui"
        compileSdk {
            version = release(libs.versions.android.compileSdk.get().toInt()) {
                minorApiLevel = libs.versions.android.compileSdkMinor.get().toInt()
            }
        }
        minSdk = libs.versions.android.minSdk.get().toInt()
        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
    }

    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain.dependencies {
            api(libs.compose.runtime)
            api(libs.compose.ui)
            implementation(libs.compose.animation.core)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material.ripple)
            implementation(libs.kotlinx.coroutines.core)
        }
        androidMain.dependencies {
            implementation(libs.androidx.core)
        }
    }
}

mavenPublishing {
    configure(KotlinMultiplatform(javadocJar = JavadocJar.Empty()))
    coordinates(group.toString(), "finik-ui", version.toString())

    providers.gradleProperty("finik.releaseVersion").orNull?.let { releaseVersion ->
        require(releaseVersion == project.version.toString() && !releaseVersion.endsWith("-SNAPSHOT", ignoreCase = true)) {
            "The release branch version ($releaseVersion) must match the library version ($version) and be a release."
        }
        publishToMavenCentral(automaticRelease = false)
        signAllPublications()
    }

    pom {
        name.set("Finik UI")
        description.set("An open-source, mobile-first design system for Compose Multiplatform, built for Android and iOS.")
        url.set("https://github.com/chknkv/Finik-UI")
        inceptionYear.set("2026")
        licenses {
            license {
                name.set("Apache License 2.0")
                url.set("https://www.apache.org/licenses/LICENSE-2.0")
            }
        }
        developers {
            developer {
                id.set("chknkv")
            }
        }
        scm {
            url.set("https://github.com/chknkv/Finik-UI")
            connection.set("scm:git:https://github.com/chknkv/Finik-UI.git")
            developerConnection.set("scm:git:ssh://git@github.com/chknkv/Finik-UI.git")
        }
    }
}
