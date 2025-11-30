plugins {
    alias(libs.plugins.jmh)
    `java-library`
}

repositories {
    mavenCentral()
}

dependencies {
    compileOnlyApi(platform(libs.adventure.bom))
    compileOnlyApi(libs.adventure.api)

    compileOnly(libs.bundles.adventure.text)

    implementation(libs.caffeine)

    testImplementation(libs.adventure.api)
    testImplementation(libs.bundles.adventure.text)
}

jmh {
    excludes = listOf("NoArgsParse")
}
