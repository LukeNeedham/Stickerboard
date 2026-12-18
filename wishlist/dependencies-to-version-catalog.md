# Move all the dependencies to the version catalog

Every dependency and plugin of the app should be declared in `gradle/libs.versions.toml` and used through the generated
`libs` accessors (`implementation(libs.koin.core)`, `alias(libs.plugins.…)`), as every other app does. Today only
`common` is there: the rest of `app/build.gradle.kts` (and the root `build.gradle.kts`) still has versions written inline
as strings (`implementation("io.insert-koin:koin-android")`, the navigation3 and serialization artifacts, the Koin BOM and
so on).

How it should look is in ci-workflows: [`docs/app-conventions.md`](https://github.com/LukeNeedham/ci-workflows/blob/main/docs/app-conventions.md#the-version-of-common)
for where versions live, and the catalog of the template app
([`templates/new-app/gradle/libs.versions.toml.tmpl`](https://github.com/LukeNeedham/ci-workflows/blob/main/templates/new-app/gradle/libs.versions.toml.tmpl))
for the layout: `[versions]`, `[libraries]` (with `version.ref`, and the BOMs used as `platform(libs.…)`) and `[plugins]`.

- Move every inline version of `app/build.gradle.kts` and `build.gradle.kts` into the catalog, plugins included.
- Keep the versions as they are: this is a move, not an upgrade. The build must give the same dependency tree.
- `common` stays as it is, the first entry of `[versions]`.
