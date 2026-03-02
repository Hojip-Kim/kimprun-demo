plugins {
    kotlin("jvm") version "2.2.21"
    kotlin("plugin.spring") version "2.2.21"
    id("org.springframework.boot") version "4.0.2"
    id("io.spring.dependency-management") version "1.1.7"
    id("org.jmailen.kotlinter") version "5.4.2"
    id("org.jetbrains.kotlinx.kover") version "0.9.7"
    kotlin("plugin.jpa") version "2.2.21"
}

group = "org.kotlin"
version = "0.0.1-SNAPSHOT"
description = "kimprun-demo"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

tasks.withType<org.springframework.boot.gradle.tasks.bundling.BootJar> {
    enabled = false
}

allprojects {
    repositories {
        mavenCentral()
    }
}

extra["springCloudVersion"] = "2025.1.0"

subprojects {

    apply(plugin = "java")
    apply(plugin = "idea")
    apply(plugin = "maven-publish")
    apply(plugin = "org.springframework.boot")
    apply(plugin = "io.spring.dependency-management")
    apply(plugin = "org.jetbrains.kotlin.jvm")
    apply(plugin = "org.jetbrains.kotlin.plugin.spring")
    apply(plugin = "org.jmailen.kotlinter")
    apply(plugin = "org.jetbrains.kotlinx.kover")

    dependencyManagement {
        imports {
            mavenBom("org.springframework.cloud:spring-cloud-dependencies:${property("springCloudVersion")}")
            mavenBom("io.github.resilience4j:resilience4j-bom:2.3.0")
        }
    }

    dependencies {
        implementation("org.springframework.boot:spring-boot-starter-actuator")
        implementation("org.springframework.boot:spring-boot-starter-data-jpa")
        implementation("org.springframework.boot:spring-boot-starter-flyway")
        implementation("org.springframework.boot:spring-boot-starter-kafka")
        implementation("org.springframework.boot:spring-boot-starter-webmvc")
        implementation("org.flywaydb:flyway-mysql")
        implementation("org.jetbrains.kotlin:kotlin-reflect")
        implementation("org.springframework.cloud:spring-cloud-starter-config")
        implementation("org.springframework.cloud:spring-cloud-starter-openfeign")
        implementation("tools.jackson.module:jackson-module-kotlin")
        runtimeOnly("com.mysql:mysql-connector-j")
        runtimeOnly("io.micrometer:micrometer-registry-prometheus")
        testImplementation("org.springframework.boot:spring-boot-starter-actuator-test")
        testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test")
        testImplementation("org.springframework.boot:spring-boot-starter-flyway-test")
        testImplementation("org.springframework.boot:spring-boot-starter-kafka-test")
        testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
        testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
        testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    }
    
    tasks.withType<org.springframework.boot.gradle.tasks.bundling.BootJar> {
        if (project.name == "db-migration") {
            enabled = false
        } else {
            when (project.name) {
                "demo-api" -> mainClass.set("org.kotlin.kimprundemo.KimprunApiDemoApplication")
                "demo-application" -> mainClass.set("org.kotlin.kimprundemo.KimprunDemoApplication")
                "demo-batch" -> mainClass.set("org.kotlin.kimprundemo.KimprunBatchDemoApplication")
                "demo-consumer" -> mainClass.set("org.kotlin.kimprundemo.KimprunConsumerDemoApplication")
            }
        }
    }

    tasks.withType<Test> {
        useJUnitPlatform()
    }

    kotlin {
        compilerOptions {
            freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
        }
    }
}

allOpen {
    annotation("jakarta.persistence.Entity")
    annotation("jakarta.persistence.MappedSuperclass")
    annotation("jakarta.persistence.Embeddable")
}
