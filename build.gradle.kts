plugins {
    id("java")
}

group = "top.nserly"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    // Source: https://mvnrepository.com/artifact/org.projectlombok/lombok
    implementation("org.projectlombok:lombok:1.18.46")
    // Source: https://mvnrepository.com/artifact/com.google.code.gson/gson
    implementation("com.google.code.gson:gson:2.14.0")
    // Source: https://mvnrepository.com/artifact/com.github.adedayo.intellij.sdk/forms_rt
    implementation("com.github.adedayo.intellij.sdk:forms_rt:142.1")
}

tasks.test {
    useJUnitPlatform()
}