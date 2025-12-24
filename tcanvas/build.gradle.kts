plugins {
    id("java")
}

group = "io.magi.tasker"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(files("$rootDir/libs/qtjambi-6.9.0.jar"))
    implementation(files("$rootDir/libs/qtjambi-svg-6.9.0.jar"))
    implementation(files("$rootDir/libs/qtjambi-svg-native-macos-6.9.0.jar"))
    implementation(files("$rootDir/libs/qtjambi-native-macos-6.9.0.jar"))

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

tasks.withType<Jar> {
    manifest {
        attributes["Implementation-Title"] to "TCanvas"
        "Implementation-Version" to version
    }
    from(sourceSets.main.get().allSource)
}

tasks.test {
    useJUnitPlatform()
}