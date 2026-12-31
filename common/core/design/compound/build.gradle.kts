plugins {
    alias(platformLibs.plugins.build.library)
    alias(platformLibs.plugins.build.library.compose)
}

android {
    namespace = "kz.rymbek.platform.common.core.design.compound"
}

dependencies {
    implementation(projects.platform.common.core.architecture)
    implementation(projects.platform.common.core.date)
    api(projects.platform.common.core.design.foundation)

    implementation(platformLibs.androidx.paging.compose)
}
