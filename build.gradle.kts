// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
	alias(libs.plugins.android.application) apply false
	alias(libs.plugins.kotlin.android) apply false
	alias(libs.plugins.kotlin.compose) apply false
	alias(libs.plugins.kotlin.serialization) apply false
	alias(libs.plugins.ktlint)
}

tasks.register("clean") { delete(layout.buildDirectory) }

configure<org.jlleitschuh.gradle.ktlint.KtlintExtension> {
	version.set(libs.versions.ktlint.get())
	coloredOutput.set(false)
}
