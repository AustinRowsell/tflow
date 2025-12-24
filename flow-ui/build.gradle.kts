plugins {
    java
    jacoco
}

group = "io.magi.tasker"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}


dependencies {
    implementation(files("$rootDir/libs/qtjambi-6.9.0.jar"))
    implementation(files("$rootDir/libs/qtjambi-svg-6.9.0.jar"))
    implementation(files("$rootDir/libs/qtjambi-test-6.9.0.jar"))
    implementation(files("$rootDir/libs/qtjambi-svg-native-macos-6.9.0.jar"))
    implementation(files("$rootDir/libs/qtjambi-native-macos-6.9.0.jar"))
    implementation(files("$rootDir/libs/qtjambi-test-native-macos-6.9.0.jar"))

    implementation(project(":backend:core-common"))
    implementation(project(":frontend:flow-ui-core"))
    implementation(project(":frontend:flow-core"))

    implementation("com.fasterxml.jackson.core:jackson-databind:2.18.2")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.18.2")
    implementation("org.quartz-scheduler:quartz:2.3.2")
    implementation("com.google.code.gson:gson:2.10")
    implementation("org.yaml:snakeyaml:2.0")
    implementation("org.graalvm.js:js:22.3.2")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    // https://mvnrepository.com/artifact/org.mockito/mockito-core
    testImplementation("org.mockito:mockito-core:5.17.0")
    testImplementation("org.junit.jupiter:junit-jupiter")
}

jacoco {
    toolVersion = "0.8.10"
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
    reports {
        xml.required.set(true)
        html.required.set(true)
    }
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport)
    jvmArgs(
        "-Djava.library.path=/Users/austinrowsell/Qt/6.9.0/macos/lib",
        "-XstartOnFirstThread",
    )
    classpath += files("/Users/austinrowsell/Qt/6.9.0/macos/lib")
}