plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.vanniktech.maven.publish)
}

group = findProperty("GROUP") as String
version = findProperty("VERSION_NAME") as String

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    api(libs.okio)

    testImplementation(libs.junit)
}

tasks.withType<Test>().configureEach {
    useJUnit()
}

mavenPublishing {
    publishToMavenCentral()
    if (System.getenv("RELEASE_SIGNING_ENABLED") == "true") {
        signAllPublications()
    }
}
