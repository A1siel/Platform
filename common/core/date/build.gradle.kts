plugins {
    alias(platformLibs.plugins.build.jvm)
}

dependencies {
    api(platformLibs.kotlinx.datetime)
    implementation(platformLibs.kotlinx.datetimeZoneinfo)
}
