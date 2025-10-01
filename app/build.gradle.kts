plugins {
    alias(libs.plugins.android.application)
    //FireBase
    id("com.google.gms.google-services")
}

android {
    namespace = "martinezruiz.javier.teatrocallejero"
    compileSdk = 36

    defaultConfig {
        applicationId = "martinezruiz.javier.teatrocallejero"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.legacy.support.v4)
    implementation(libs.lifecycle.livedata.ktx)
    implementation(libs.lifecycle.viewmodel.ktx)
    implementation(libs.preference)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    //FireBase
    implementation(platform("com.google.firebase:firebase-bom:34.3.0"))
    implementation("com.google.firebase:firebase-analytics")

    //FireStore
    implementation("com.google.firebase:firebase-firestore")

    //Authentication Firebase
    implementation("com.firebaseui:firebase-ui-auth:9.0.0")

    //Observables
    implementation("io.reactivex.rxjava3:rxandroid:3.0.2")
    implementation("io.reactivex.rxjava3:rxjava:3.1.12")

    //Authentication with google
    implementation("androidx.credentials:credentials:1.3.0")
    implementation("androidx.credentials:credentials-play-services-auth:1.3.0")
    implementation("com.google.android.libraries.identity.googleid:googleid:1.1.1")

    implementation("androidx.activity:activity:1.6.0-alpha05")


    //Navegacion
    implementation("androidx.navigation:navigation-ui:2.9.5")
    implementation ("androidx.navigation:navigation-fragment:2.9.5")

    //Jackson
    implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-xml:2.20.0")
//    Sin Woodstox, Jackson no puede acceder a XMLStreamReader, ya que no está incluido por defecto en Android.
    implementation("com.fasterxml.woodstox:woodstox-core:7.1.1")
    implementation ("javax.xml.stream:stax-api:1.0-2")






}