pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    // Lets Gradle auto-download a matching JDK (e.g. 17) when the toolchain a module requests
    // isn't discoverable locally — Homebrew's openjdk@17 is keg-only and isn't symlinked into
    // the standard macOS JDK location, so without this, toolchain resolution just fails.
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "RiversideClinic"

include(
    ":app",
    ":sdui-schema",
    ":sdui-transport",
    ":sdui-engine",
    ":sdui-components",
    ":design-system",
)
