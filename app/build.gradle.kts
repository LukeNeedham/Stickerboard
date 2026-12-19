plugins {
	alias(libs.plugins.android.application)
	alias(libs.plugins.kotlin.android)
	alias(libs.plugins.kotlin.compose)
	alias(libs.plugins.kotlin.serialization)
	alias(libs.plugins.ktlint)
}

android {
	compileSdk = 36
	buildToolsVersion = "36.0.0"
	namespace = "com.lukeneedham.stickerboard"

	androidResources {
		generateLocaleConfig = true
	}

	buildFeatures {
		compose = true
		buildConfig = true
	}

	defaultConfig {
		applicationId = "com.lukeneedham.stickerboard"
		minSdk = 26
		targetSdk = 36
		versionCode = 20250217
		versionName = "20250217"
		testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
		// Fixed name so the APK is always at app/build/outputs/apk/<variant>/app-<variant>.apk, which
		// the shared CI workflow relies on (the version is not part of the file name)
		setProperty("archivesBaseName", "app")
	}

	signingConfigs {
		getByName("debug") {
			// Use a fixed, checked-in debug keystore instead of the machine-local
			// ~/.android/debug.keystore. CI runners are ephemeral, so without this
			// every CI build would be signed with a freshly generated key, and
			// Android refuses to install an APK over an existing install with the
			// same applicationId but a different signing certificate (the "app
			// with same ID already exists" error).
			storeFile = file("debug.keystore")
			storePassword = "android"
			keyAlias = "androiddebugkey"
			keyPassword = "android"
		}
	}

	buildTypes {
		getByName("debug") {
			versionNameSuffix = "-debug"
			signingConfig = signingConfigs.getByName("debug")
		}
		// Debug-signed but not debuggable, so it can be installed over the debug build and measured
		// for scroll performance without Compose's debug-build overhead skewing the result.
		create("perf") {
			initWith(getByName("release"))
			versionNameSuffix = "-perf"
			signingConfig = signingConfigs.getByName("debug")
			matchingFallbacks += "release"
		}
		getByName("release") {
			proguardFiles("proguard-android-optimize.txt", "proguard-rules.pro")
			isMinifyEnabled = false
		}
	}

	compileOptions {
		sourceCompatibility(JavaVersion.VERSION_17)
		targetCompatibility(JavaVersion.VERSION_17)
	}
}

kotlin {
	compilerOptions {
		jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
	}
}

// The perf build exists only to measure performance; skip the release-only "lint vital" gate for it
// (it's a non-debuggable build type, so lint vital would otherwise fail it on existing lint errors).
tasks.matching { it.name.startsWith("lintVital") && it.name.endsWith("Perf") }.configureEach {
	enabled = false
}

dependencies {
	implementation(libs.kotlin.stdlib)
	implementation(libs.androidx.core.ktx)
	implementation(libs.androidx.appcompat)
	implementation(libs.material)
	implementation(libs.androidx.datastore.preferences)
	implementation(libs.coil)
	implementation(libs.coil.gif)
	implementation(libs.coil.video)
	implementation(libs.coil.svg)
	implementation(libs.coil.compose)
	implementation(platform(libs.androidx.compose.bom))
	implementation(libs.androidx.compose.ui)
	implementation(libs.androidx.compose.foundation)
	implementation(libs.androidx.compose.material3)
	implementation(libs.androidx.compose.ui.tooling.preview)
	debugImplementation(libs.androidx.compose.ui.tooling)
	implementation(libs.androidx.activity.compose)
	implementation(libs.androidx.lifecycle.runtime.ktx)
	implementation(libs.androidx.lifecycle.runtime.compose)
	implementation(libs.androidx.lifecycle.viewmodel.ktx)
	implementation(libs.androidx.lifecycle.viewmodel.compose)
	implementation(libs.androidx.savedstate.ktx)
	implementation(libs.androidx.navigation3.runtime)
	implementation(libs.androidx.navigation3.ui)
	implementation(libs.kotlinx.serialization.core)
	implementation(libs.androidx.gridlayout)
	implementation(platform(libs.koin.bom))
	implementation(libs.koin.android)
	implementation(libs.koin.androidx.compose)
	implementation(libs.common)
	androidTestImplementation(libs.junit)
	androidTestImplementation(libs.androidx.test.core)
	androidTestImplementation(libs.androidx.test.ext.junit)
	androidTestImplementation(libs.androidx.test.espresso.core)
}

configure<org.jlleitschuh.gradle.ktlint.KtlintExtension> {
	version.set(libs.versions.ktlint.get())
	android.set(true)
	coloredOutput.set(false)
}
