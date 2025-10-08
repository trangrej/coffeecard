plugins {
    // modules define their own plugins
}

allprojects {
    repositories {
        mavenCentral()
    }
}

subprojects {
    plugins.withType<JavaPlugin> {
        the<JavaPluginExtension>().toolchain {
            languageVersion.set(JavaLanguageVersion.of(17))
        }
        tasks.withType<Test>().configureEach {
            useJUnitPlatform()
        }
    }
}
