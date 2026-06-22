import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Properties

plugins {
    // id("com.github.johnrengelman.shadow") version "8.0.0"
        // Source: https://mvnrepository.com/artifact/com.gradleup.shadow/com.gradleup.shadow.gradle.plugin
    id("com.gradleup.shadow") version "9.4.1"

    application
}

repositories {

    mavenCentral()
}

dependencies {

    testImplementation(libs.junit)
    implementation(libs.guava)


    // Source: https://mvnrepository.com/artifact/org.apache.commons/commons-lang3
    implementation("org.apache.commons:commons-lang3:3.20.0")
    // Source: https://mvnrepository.com/artifact/ch.qos.logback/logback-classic
    implementation("ch.qos.logback:logback-classic:1.5.32")
    // Source: https://mvnrepository.com/artifact/org.slf4j/slf4j-api
    implementation("org.slf4j:slf4j-api:2.0.17")
}


java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

application {
    mainClass = "org.itip.App"
}

tasks.shadowJar {
    manifest {
        attributes("Main-Class" to "org.itip.App")
    }
}

abstract class PrintInfoTask : DefaultTask() {
    @get:Input
    abstract val projectName: Property<String>
    
    @get:Input
    abstract val gradleVersion: Property<String>

    @TaskAction
    fun print() {
        println("======================================")
        println("This is my first custom task!")
        println("Project: ${project.name}")
        println("Gradle Version: ${project.gradle.gradleVersion}")
        println("======================================")
    }
}

tasks.register<PrintInfoTask>("printInfo") {
    group = "Custom"
    description = "Print info about the project"
    projectName.set(project.name)
    gradleVersion.set(project.gradle.gradleVersion)
}



abstract class GenerateBuildPassportTask : DefaultTask() {
    @get:OutputFile
    abstract val outputFile: RegularFileProperty

    @TaskAction
    fun generate() {
        val file = outputFile.get().asFile
        file.parentFile.mkdirs()
        
        val props = Properties()
        props.setProperty("build.user", System.getenv("USER") ?: System.getenv("USERNAME") ?: "Unknown")
        props.setProperty("build.os", System.getProperty("os.name"))
        props.setProperty("build.java.version", System.getProperty("java.version"))
        props.setProperty("build.time", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
        props.setProperty("build.greeting", "Hello from Gradle Build Passport!")
        
        file.writer().use { writer ->
            props.store(writer, "Generated Build Passport")
        }
    }
}

val generateBuildPassport = tasks.register<GenerateBuildPassportTask>("generateBuildPassport") {
    group = "Build Setup"
    description = "Generates build-passport.properties with build information"
    outputFile.set(layout.projectDirectory.file("src/main/resources/build-passport.properties"))
}

tasks.named("processResources") {
    dependsOn(generateBuildPassport)
}