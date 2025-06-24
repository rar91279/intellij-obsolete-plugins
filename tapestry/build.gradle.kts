plugins {
    id("java")
    id("org.jetbrains.intellij.platform") version "2.6.0"
    id("org.jetbrains.intellij.platform.migration") version "2.6.0"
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
        sourceCompatibility = "17"
        targetCompatibility = "17"
    }

    intellijPlatform {
        pluginConfiguration{

            ideaVersion {
                sinceBuild = "251"
                untilBuild = "261.*"
            }
        }
    }
}

dependencies {
    intellijPlatform {
        create("IU", "2025.1")
        bundledPlugins(listOf(
            "com.intellij.javaee",
            "com.intellij.css",
            "com.intellij.properties"
        ))
    }
    implementation("commons-chain:commons-chain:1.2")
    testImplementation("org.testng:testng:7.8.0")
    testImplementation("org.easymock:easymock:5.2.0")
    testImplementation("org.objenesis:objenesis:3.3")
    testImplementation("org.xmlunit:xmlunit-core:2.9.1")
    testImplementation("org.xmlunit:xmlunit-matchers:2.9.1")
}
