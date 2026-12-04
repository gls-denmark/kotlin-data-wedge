// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    dependencies {
        classpath(libs.kotlin.gradle.plugin)
    }
}
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    id("nl.littlerobots.version-catalog-update") version "1.1.2"
}

// Use this to upgrade the toml file: ./gradlew versionCatalogUpdate
versionCatalogUpdate {
    versionSelector(nl.littlerobots.vcu.plugin.resolver.VersionSelectors.STABLE)
}