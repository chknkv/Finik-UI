import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeCompiler)
}

// Derive the Catalog's swatches from the library source without publishing palette primitives.
val generateCatalogPalette = tasks.register("generateCatalogPalette") {
    val palette = rootProject.layout.projectDirectory.file(
        "library/src/commonMain/kotlin/io/github/chknkv/finik/ui/theme/config/FinikPalette.kt",
    )
    val output = layout.buildDirectory.dir("generated/catalogPalette/commonMain")
    inputs.file(palette)
    outputs.dir(output)
    doLast {
        val entries = palette.asFile.readLines().mapNotNull { line ->
            val declaration = line.substringBefore("//").trim()
            if (!declaration.startsWith("internal val ")) return@mapNotNull null
            val name = declaration.removePrefix("internal val ").substringBefore('=').substringBefore(':').trim()
            val value = declaration.substringAfter('=').trim()
            require(value.startsWith("Color(")) { "Unsupported palette declaration: $name" }
            "    \"$name\" to $value,"
        }
        check(entries.isNotEmpty()) { "No palette colors found in ${palette.asFile}" }
        output.get().file("CatalogPalette.kt").asFile.writeText(
            """
            |package io.github.chknkv.finik.demo
            |
            |import androidx.compose.ui.graphics.Color
            |
            |internal val catalogPalette = listOf(
            |${entries.joinToString("\n")}
            |)
            """.trimMargin(),
        )
    }
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64(),
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "FinikCatalog"
            isStatic = true
        }
    }
    android {
        namespace = "io.github.chknkv.finik.demo.shared"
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
    sourceSets {
        commonMain { kotlin.srcDir(generateCatalogPalette) }
        commonMain.dependencies {
            implementation(project(":library"))
            implementation(libs.androidx.navigationevent.compose)
            implementation(libs.compose.animation.core)
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.ui)
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.multiplatform.settings)
        }
    }
}
