plugins {
  id("java")
  id("org.jetbrains.intellij.platform") version "2.6.0"
}

group = "com.intellij"
version = "223.7571.175"

repositories {
  mavenCentral()
  intellijPlatform {
    defaultRepositories()
  }
}

intellij {
  version.set("2025.1")
  type.set("IU") // Target IDE Platform

  plugins.set(listOf(
    "com.intellij.javaee",
    "com.intellij.css",
    "com.intellij.properties"
  ))
}

sourceSets.getByName("main") {
  java.srcDir("src/main/gen")
}

tasks {
  withType<JavaCompile> {
    sourceCompatibility = "17"
    targetCompatibility = "17"
  }

  patchPluginXml {
    sinceBuild.set("251")
    untilBuild.set("261.*")
  }
}

dependencies {
  implementation("commons-chain:commons-chain:1.2")

  testImplementation("org.testng:testng:7.8.0")
  testImplementation("org.easymock:easymock:5.2.0")
  testImplementation("org.objenesis:objenesis:3.3")
  testImplementation("org.xmlunit:xmlunit-core:2.9.1")
  testImplementation("org.xmlunit:xmlunit-matchers:2.9.1")
}
