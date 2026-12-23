plugins {
    alias(platformLibs.plugins.build.library)
    alias(platformLibs.plugins.build.library.compose)
}

android {
    namespace = "kz.rymbek.platform.common.base.feature"
}

dependencies {
    implementation(projects.platform.common.base.model)


    implementation(platformLibs.konform.jvm)
    //implementation(projects.platform.common.core.validation)

    //viewModel support
    implementation(platformLibs.androidx.lifecycle.viewmodelKtx)
    implementation(platformLibs.orbit.core)

    //PagingData
    implementation(platformLibs.androidx.paging.common)

    //TextFieldState
    implementation(platformLibs.androidx.compose.foundation)
}
