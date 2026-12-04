plugins {
    kotlin("jvm") version "2.5.0"
    kotlin("plugin.spring") version "2.5.0"
    id("org.springframework.boot") version "4.2.0"
    id("io.spring.dependency-management") version "1.1.7"
    id("com.skillsjars.gradle-plugin") version "0.2.0"
}

kotlin {
    jvmToolchain(25)
    compilerOptions {
        allWarningsAsErrors = true
    }
}

dependencies {
    implementation(platform("org.springframework.ai:spring-ai-bom:2.1.0"))
    implementation("org.springframework.ai:spring-ai-starter-model-bedrock-converse")

    // Agent Skills, extracted with ./gradlew extractSkillsJars
    skill("com.jamesward:skills:0.0.29")
}

skillsjars {
    outputDir.set(layout.projectDirectory.dir(".kiro/skills"))
}
