# Finik-UI

[![Latest version on Maven Central](https://img.shields.io/maven-central/v/io.github.chknkv/finik-ui?label=Maven%20Central&color=2F8158)](https://central.sonatype.com/artifact/io.github.chknkv/finik-ui)
[![Apache License 2.0](https://img.shields.io/badge/License-Apache%202.0-2F8158)](LICENSE)
[![Live Demo: Coming soon](https://img.shields.io/badge/Live_Demo-Coming_soon-2F8158)](demo/ "Finik Catalog source code · App Store and Google Play releases planned")

[![Built with Kotlin 2.5.0](https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Built with Compose Multiplatform 1.13.0](https://img.shields.io/badge/Compose_Multiplatform-1.13.0-4285F4?logo=jetpackcompose&logoColor=white)](https://kotlinlang.org/compose-multiplatform/)
![Android API 24+](https://img.shields.io/badge/Android-API%2024%2B-3DDC84?logo=android&logoColor=white)
![iOS](https://img.shields.io/badge/iOS-000000?logo=apple&logoColor=white)

Finik UI is a Compose Multiplatform design system for Android and iOS with reusable components and a customizable theme.

```kotlin
@Composable
fun MyApp() {
    FinikTheme {
        FinikLabel(
            config = FinikLabelConfig(
                text = "Online",
                tone = FinikLabelConfig.Tone.ACCENT,
                dot = true,
            ),
        )
    }
}
```

> See Finik-UI in action [here](TODO).

## Components

TODO

## Using in your projects

#### Maven

For Android builds that support AARs, enable [Google's Maven repository](https://maven.google.com/) and add this dependency to your `pom.xml`.

```xml
<dependency>
    <groupId>io.github.chknkv</groupId>
    <artifactId>finik-ui-android</artifactId>
    <version>0.2.0</version>
    <type>aar</type>
</dependency>
```

#### Gradle

Configure `google()` and `mavenCentral()` in your project's dependency repositories. Add Finik UI to `commonMain` in your Kotlin Multiplatform module's `build.gradle.kts`.

```kotlin
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation("io.github.chknkv:finik-ui:0.2.0")
        }
    }
}
```

## Documentation & Contributing

- [Documentation](docs/README.md) — Explore components, screenshots, and usage examples.
- [Contributing](CONTRIBUTING.md) — Learn how to report issues, propose changes, and submit pull requests.
- [Changelog](CHANGELOG.md) — Review release highlights, breaking changes, and migration notes.
