plugins {
    id("java")
    id("application")
}

application {
    mainClass.set("interpreter.Main")
}

repositories {
    mavenCentral()
}

dependencies {
    add("testImplementation", "org.junit.jupiter:junit-jupiter-api:5.10.0")
    add("testRuntimeOnly", "org.junit.jupiter:junit-jupiter-engine:5.10.0")
    add("testRuntimeOnly", "org.junit.platform:junit-platform-launcher:1.10.0")
}

tasks.withType<Test> {
    useJUnitPlatform()
}

tasks.withType<JavaExec> {
    standardInput = System.`in`
    workingDir = projectDir
}