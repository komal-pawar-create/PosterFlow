// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.kotlin.compose) apply false
  alias(libs.plugins.google.devtools.ksp) apply false
  alias(libs.plugins.google.services) apply false
  alias(libs.plugins.roborazzi) apply false
  alias(libs.plugins.secrets) apply false
}

val externalBuildRoot = file(
  "${System.getProperty("user.home")}/.gradle-poster-maker-build/${rootProject.name.replace(" ", "_")}"
)

layout.buildDirectory.set(externalBuildRoot.resolve("root"))

subprojects {
  layout.buildDirectory.set(externalBuildRoot.resolve(name))
}
