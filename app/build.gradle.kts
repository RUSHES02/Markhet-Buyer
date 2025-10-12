import org.gradle.kotlin.dsl.android
import java.util.Properties

plugins {
	alias(libs.plugins.android.application)
	alias(libs.plugins.kotlin.android)
	alias(libs.plugins.kotlin.compose)
	alias(libs.plugins.kotlin.serialization)
	alias(libs.plugins.google.gms.google.services)
	id("kotlin-kapt")
	alias(libs.plugins.androidx.room)
	alias(libs.plugins.google.firebase.crashlytics)
}

android {
	namespace = "enp.oneroot.marketplace"
	compileSdk = 36
	
	signingConfigs {
		create("release") {
			storeFile = file("C:\\Users\\Abhijaan\\Downloads\\katao-x27vnt-keystore (1)\\katao-x27vnt-keystore\\katao-x27vnt-keystore.jks") // Path to your keystore file
			storePassword = "ba7fe9b8d56b16fd76905cb66998c613" // Keystore password
			keyAlias = "katao-x27vnt" // Key alias
			keyPassword = "ba7fe9b8d56b16fd76905cb66998c613" // Key password
		}
	}
	bundle{
		language {
			enableSplit = true
		}
	}
	
	defaultConfig {
		applicationId = "enp.oneroot.marketplace"
		minSdk = 27
		targetSdk = 36
		versionCode = 59
		versionName = "3.1.0"
		
		testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
		
		vectorDrawables {
			useSupportLibrary = true
		}
//		resourceConfigurations += arrayOf("en", "hi", "kn", "ta")
		
		android.buildFeatures.buildConfig = true
		val properties = Properties()
		properties.load(project.rootProject.file("local.properties").inputStream())
		buildConfigField("String", "MAPS_API_KEY", "\"${properties.getProperty("MAPS_API_KEY")}\"")
		buildConfigField("String", "PINCODE_URL", "\"${properties.getProperty("PINCODE_URL")}\"")
		buildConfigField("String", "CUS_SER", "\"${properties.getProperty("CUS_SER")}\"")
        buildConfigField("String", "ORDER_CUS_SER", "\"${properties.getProperty("ORDER_CUS_SER")}\"")
		buildConfigField("String", "AMPLITUDE", "\"${properties.getProperty("AMPLITUDE")}\"")

		manifestPlaceholders["clevertap_acc_id"] = properties.getProperty("DEBUG_CT_ACC_ID")
		manifestPlaceholders["clevertap_token"] = properties.getProperty("DEBUG_CT_TOKEN")
//		javaCompileOptions {
//			annotationProcessorOptions {
//				arguments(mapOf("room.schemaLocation" to "$projectDir/schemas"))
//			}
//		}
	}

	// Add this block
	room {
		schemaDirectory("$projectDir/schemas")
	}

	buildTypes {
		debug {
//			isMinifyEnabled = true
			val properties = Properties()
			properties.load(project.rootProject.file("local.properties").inputStream())
			buildConfigField("String", "BASE_URL", "\"${properties.getProperty("DEV_URL")}\"")
			buildConfigField("String", "MIXPANEL", "\"${properties.getProperty("MIXPANEL")}\"")
			buildConfigField("String", "SMARTLOOK", "\"${properties.getProperty("SMARTLOOK")}\"")
			buildConfigField("Boolean", "IS_DEBUG_BUILD", "true")

			manifestPlaceholders["clevertap_acc_id"] = properties.getProperty("DEBUG_CT_ACC_ID")
			manifestPlaceholders["clevertap_token"] = properties.getProperty("DEBUG_CT_TOKEN")
		}
		release {
			val properties = Properties()
			properties.load(project.rootProject.file("local.properties").inputStream())
			buildConfigField("String", "BASE_URL", "\"${properties.getProperty("PROD_URL")}\"")
			buildConfigField("String", "MIXPANEL", "\"${properties.getProperty("PROD_MIXPANEL")}\"")
			buildConfigField("String", "SMARTLOOK", "\"${properties.getProperty("SMARTLOOK")}\"")	
			buildConfigField("Boolean", "IS_DEBUG_BUILD", "false")

			manifestPlaceholders["clevertap_acc_id"] = properties.getProperty("RELEASE_CT_ACC_ID")
			manifestPlaceholders["clevertap_token"] = properties.getProperty("RELEASE_CT_TOKEN")
			isMinifyEnabled = true
			isDebuggable = false
//			isShrinkResources = true
			proguardFiles(
				getDefaultProguardFile("proguard-android-optimize.txt"),
				"proguard-rules.pro"
			)
			signingConfig = signingConfigs.getByName("release")
		}
	}
	compileOptions {
		sourceCompatibility = JavaVersion.VERSION_11
		targetCompatibility = JavaVersion.VERSION_11
	}
	kotlinOptions {
		jvmTarget = "11"
	}
	buildFeatures {
		compose = true
	}
}

dependencies {
	
	implementation(libs.androidx.core.ktx)
	implementation(libs.androidx.lifecycle.runtime.ktx)
	implementation(libs.androidx.activity.compose)
	implementation(platform(libs.androidx.compose.bom))
	implementation(libs.androidx.ui)
	implementation(libs.androidx.ui.graphics)
	implementation(libs.androidx.ui.tooling.preview)
	implementation(libs.androidx.material3)
	implementation(libs.firebase.messaging)
	implementation(libs.androidx.runner)
	implementation(libs.firebase.crashlytics)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
	androidTestImplementation(libs.androidx.junit)
	androidTestImplementation(libs.androidx.espresso.core)
	androidTestImplementation(platform(libs.androidx.compose.bom))
	androidTestImplementation(libs.androidx.ui.test.junit4)
	debugImplementation(libs.androidx.ui.tooling)
	debugImplementation(libs.androidx.ui.test.manifest)
	implementation(libs.androidx.core)
	//koin
	implementation(libs.bundles.koin)
	//ktor
	implementation(libs.bundles.ktor)
	//icons
	implementation(libs.compose.material.icons.extended)
	//coil
	implementation(libs.coil.compose)
	implementation(libs.coil.network.okhttp)
	//type safe navigation compose
	implementation(libs.androidx.navigation.compose)
	//kotlinx serialization
	implementation(libs.kotlinx.serialization.json)
	//lifecycle viewModel
	implementation(libs.androidx.lifecycle.viewmodel)
	//google play
	implementation(libs.play.services.auth)
	implementation(libs.play.services.location)
	//maps
//	implementation(libs.play.services.maps)
	implementation(libs.maps.compose)
//	implementation(libs.play.services)
	//pagination
	implementation(libs.androidx.paging.runtime)
	implementation(libs.paging.compose)
	//acomponist
	implementation(libs.accompanist.permissions)
	//room
	implementation(libs.bundles.room)
	kapt(libs.androidx.room.compiler)
	//gson
	implementation(libs.gson)
	//mixpanel
	implementation(libs.mixpanel.android)
	//in app updates
	implementation(libs.app.update)
	implementation(libs.app.update.ktx)
	//appcompat
	implementation (libs.androidx.appcompat)
	implementation (libs.androidx.appcompat.resources)
	//clervertap
//	implementation(libs.clevertap.hms.sdk)
	implementation(libs.clevertap.android.sdk)
	implementation (libs.androidx.recyclerview)
	implementation (libs.androidx.viewpager)
	implementation (libs.material)
	implementation (libs.glide)
	//smartlook
//	implementation (libs.sentry.android)
//	implementation (libs.sentry.compose.android)
	//amplitude
	implementation(libs.analytics.android)
	implementation(libs.plugin.session.replay.android)
}