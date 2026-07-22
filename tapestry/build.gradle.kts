import org.jetbrains.intellij.platform.gradle.TestFrameworkType

plugins {
    id("java")
    id("org.jetbrains.intellij.platform") version "2.18.1"
}

group = "com.intellij"
version = "223.7571.175"

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

sourceSets.getByName("main") {
    java.srcDir("src/main/gen")
}

tasks {
    withType<JavaCompile> {
        sourceCompatibility = "25"
        targetCompatibility = "25"
        options.isFork = true
        options.forkOptions.executable = "C:/Program Files/Zulu/zulu-25/bin/javac.exe"
        options.compilerArgs.add("--enable-preview")
    }

    buildSearchableOptions {
        enabled = false
    }
}

intellijPlatform {
    pluginConfiguration {
        ideaVersion {
            sinceBuild = "251"
            untilBuild = "262.*"
        }
    }
}

dependencies {
    intellijPlatform {
        create("IU", "2026.2")
        bundledPlugins(listOf(
            "com.intellij.java",
            "org.jetbrains.idea.maven",
            "com.intellij.javaee",
            "com.intellij.css",
            "com.intellij.properties"
        ))
        bundledModule("intellij.relaxng")
        testFramework(TestFrameworkType.Platform)
        testFramework(TestFrameworkType.Plugin.Java)
    }
    implementation("org.apache.maven:maven-model:3.8.1")
    implementation("commons-chain:commons-chain:1.2")
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.testng:testng:7.8.0")
    testImplementation("org.easymock:easymock:5.2.0")
    testImplementation("org.objenesis:objenesis:3.3")
    testImplementation("org.xmlunit:xmlunit-core:2.9.1")
    testImplementation("org.xmlunit:xmlunit-matchers:2.9.1")
}
