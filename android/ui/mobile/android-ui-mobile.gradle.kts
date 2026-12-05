import config.DeviceFlavour
import config.DeviceFlavour.Companion.implementation

plugins {
    libs.plugins.apply {
        alias(androidLibrary)
        alias(safeArgsKotlin) // todo can be removed once compose migration done
        alias(jetbrainsCompose)
        alias(kotlinPluginCompose)
    }
}

android {
    ProjectSettings.apply {
        namespace = Modules.Android.UI.mobile.packageName
        compileSdk = COMPILE_SDK_VERSION
        compileSdkMinor = COMPILE_SDK_MINOR_VERSION
        defaultConfig.minSdk = MIN_SDK_VERSION

        compileOptions {
            sourceCompatibility = JAVA_VERSION
            targetCompatibility = JAVA_VERSION

            // needed for gitlive remoteconfig, we have it in app module though
            isCoreLibraryDesugaringEnabled = true
        }
    }

    buildFeatures {
        viewBinding = true
        compose = true
        buildConfig = true
    }

    DeviceFlavour.apply {
        flavorDimensions.addAll(listOf(flavorDimension))

        productFlavors {
            create(google) {
                dimension = flavorDimension
            }

            create(huawei) {
                dimension = flavorDimension
            }
        }
    }
}

dependencies {
    libs.submob.apply {
        implementation(scopemob)
        implementation(basemob)
    }

    libs.apply {
        common.apply {
            implementation(navigationCompose)
            implementation(kermit)
        }
        jvm.apply {
            testImplementation(test)
        }
        android.apply {
            implementation(activityCompose)
            implementation(composeMaterial3)
            debugImplementation(composeUiTooling)
            implementation(composeUiToolingPreview)
            implementation(androidMaterial)
            implementation(constraintLayout)
            implementation(navigation)
            implementation(koinAndroid)
            implementation(koinCompose)
            implementation(lifecycleRuntime)
            implementation(splashScreen)
            implementation(rootBeer)

            coreLibraryDesugaring(androidDesugaring)
        }

        android.google.apply {
            DeviceFlavour.GOOGLE.implementation(playCoreReview)
        }
    }

    implementation(project(Modules.Common.Core.model))

    Modules.Android.Core.apply {
        implementation(project(billing))
        implementation(project(ad))
    }

    Modules.Client.Core.apply {
        implementation(project(shared))
        implementation(project(viewModel))
        implementation(project(res))
        implementation(project(analytics))
    }

    Modules.Client.ViewModel.apply {
        implementation(project(main))
        implementation(project(calculator))
        implementation(project(currencies))
        implementation(project(settings))
        implementation(project(selectCurrency))
        implementation(project(watchers))
        implementation(project(premium))
    }
}
