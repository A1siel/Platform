package kz.rymbek.platform.common.base.convention

import com.diffplug.gradle.spotless.SpotlessExtension
import kz.rymbek.platform.common.base.convention.extensions.applyPlugin
import kz.rymbek.platform.common.base.convention.extensions.platformLibs
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

internal fun Project.configureSpotlessForAndroid() {
    configureSpotlessCommon()

    extensions.configure<SpotlessExtension> {
        format("xml") {
            target("src/**/*.xml")
            // Look for the first XML tag that isn't a comment (<!--) or the xml declaration (<?xml)
            //licenseHeaderFile(rootDir.resolve("spotless/copyright.xml"), "(<[^!?])")
            endWithNewline()
        }
    }
}

internal fun Project.configureSpotlessForJvm() {
    configureSpotlessCommon()
}

internal fun Project.configureSpotlessForRootProject() {
    applyPlugin(platformLibs.plugins.spotless)
    extensions.configure<SpotlessExtension> {
        kotlin {
            target("convention/core/src/**/*.kt")
            ktlint(platformLibs.versions.ktlint.get())
                .editorConfigOverride(
                    mapOf("android" to "true"),
                )
            //licenseHeaderFile(rootDir.resolve("spotless/copyright.kt"))
            endWithNewline()
        }
        format("kts") {
            target("*.kts")
            target("convention/*.kts")
            target("convention/core/*.kts")
            // Look for the first line that doesn't have a block comment (assumed to be the license)
            //licenseHeaderFile(rootDir.resolve("spotless/copyright.kts"), "(^(?![\\/ ]\\*).*$)")
            endWithNewline()
        }
    }
}

private fun Project.configureSpotlessCommon() {
    applyPlugin(platformLibs.plugins.spotless)
    extensions.configure<SpotlessExtension> {
        kotlin {
            target("src/**/*.kt")
            ktlint(platformLibs.versions.ktlint.get())
                .editorConfigOverride(
                    mapOf("android" to "true"),
                )
            //licenseHeaderFile(rootDir.resolve("spotless/copyright.kt"))
            endWithNewline()
        }
        format("kts") {
            target("*.kts")
            // Look for the first line that doesn't have a block comment (assumed to be the license)
            //licenseHeaderFile(rootDir.resolve("spotless/copyright.kts"), "(^(?![\\/ ]\\*).*$)")
            endWithNewline()
        }
    }
}
