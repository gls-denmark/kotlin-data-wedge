plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.serialization)
    id("maven-publish")
}

val libraryGroupId = "dk.gls"
val libraryArtifactId = "kotlin-data-wedge"
val libraryVersion = "0.0.10"

android {
    namespace = "dk.gls.kdw"
    compileSdk = 37

    defaultConfig {
        minSdk = 30

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    testOptions {
        unitTests {
            isIncludeAndroidResources = true
        }
    }
    packaging {
        resources.excludes.addAll(
            listOf(
                "META-INF/LICENSE.md",
                "META-INF/LICENSE-notice.md"
            )
        )
    }
    publishing {
        singleVariant("release") {
            withSourcesJar()
            withJavadocJar()   // optional
        }
    }
}

dependencies {
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.kotlin.reflect)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)

    /* Test */
    androidTestImplementation(libs.androidx.test.ext.junit.androidx.test.ext.junit)
    androidTestImplementation(libs.androidx.test.espresso.core)
    testImplementation(libs.junit)
    testImplementation(libs.robolectric)
}

publishing {
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/gls-denmark/kotlin-data-wedge")
            credentials {
                username = getEnvironmentVariable("GIT_USERNAME")
                password = getEnvironmentVariable("GIT_AUTH_TOKEN")
            }
        }
    }
    publications {
        register<MavenPublication>("release") {
            groupId = libraryGroupId
            artifactId = libraryArtifactId
            version = libraryVersion

            afterEvaluate {
                from(components["release"])
            }
        }
    }
}

fun getEnvironmentVariable(variableName: String): String {
    return try {
        //Try to get the variable from gradle.properties
        extra[variableName].toString()
    } catch (e: ExtraPropertiesExtension.UnknownPropertyException) {
        //Try to get the variable from the environment
        System.getenv(variableName)
            .let {
                if (it?.isNotEmpty() == true) {
                    "$it"
                } else {
                    "\"\""
                }
            }
    }
}