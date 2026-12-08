# Finik UI

## Installation

Make sure `google()` and `mavenCentral()` are configured in your project's dependency repositories. Once `0.1.0` is published, add the dependency to your Kotlin Multiplatform module's `build.gradle.kts`:

```kotlin
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation("io.github.chknkv:finik-ui:0.1.0")
        }
    }
}
```

## Usage

Wrap your Compose UI in `FinikTheme`:

```kotlin
import androidx.compose.runtime.Composable
import io.github.chknkv.finik.ui.theme.FinikTheme

@Composable
fun App() {
    FinikTheme {
        // Your Compose content.
    }
}
```

## License

Finik UI is licensed under the [Apache License 2.0](LICENSE).
