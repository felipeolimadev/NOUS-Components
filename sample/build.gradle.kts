plugins { alias(libs.plugins.android.application); alias(libs.plugins.kotlin.compose) }
val nousPath = providers.environmentVariable("NOUS_SIGNING_KEYSTORE_PATH").orNull
val nousStore = providers.environmentVariable("NOUS_SIGNING_STORE_PASSWORD").orNull
val nousAlias = providers.environmentVariable("NOUS_SIGNING_KEY_ALIAS").orNull
val nousPassword = providers.environmentVariable("NOUS_SIGNING_KEY_PASSWORD").orNull
val nousSigned = listOf(nousPath,nousStore,nousAlias,nousPassword).all { !it.isNullOrBlank() }
val nousRun = providers.environmentVariable("GITHUB_RUN_NUMBER").orNull?.toLongOrNull()
val nousAttempt = providers.environmentVariable("GITHUB_RUN_ATTEMPT").orNull?.toLongOrNull()
val nousCode = if (nousRun != null && nousAttempt != null) {
    require(nousRun in 1L..2_099_999L && nousAttempt in 1L..999L)
    (nousRun*1000+nousAttempt).toInt()
} else 1

android { namespace="com.felipeserver.nous.sample"; compileSdk=37; defaultConfig { applicationId="com.felipeserver.nous.sample"; minSdk=31; targetSdk=37; versionCode = nousCode; versionName = if (nousRun != null) "1.0-ci.$nousRun.$nousAttempt" else "1.0" }; buildFeatures { compose=true }; compileOptions { sourceCompatibility=JavaVersion.VERSION_11; targetCompatibility=JavaVersion.VERSION_11 } }
dependencies { implementation(project(":designsystem")); implementation(platform(libs.androidx.compose.bom)); implementation(libs.androidx.compose.ui); implementation(libs.androidx.compose.ui.tooling.preview); implementation(libs.androidx.compose.material3); implementation(libs.androidx.activity.compose) }

if (nousSigned) {
    require(file(requireNotNull(nousPath)).isFile)
    android {
        signingConfigs.create("nousUnified") {
            storeFile = file(requireNotNull(nousPath))
            storeType = "PKCS12"
            storePassword = nousStore
            keyAlias = nousAlias
            keyPassword = nousPassword
        }
        buildTypes.getByName("debug").signingConfig = signingConfigs.getByName("nousUnified")
    }
}
