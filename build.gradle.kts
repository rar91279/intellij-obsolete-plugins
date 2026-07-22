fun properties(key: String) = project.findProperty(key).toString()

plugins {
    id("java")
}

tasks {
    wrapper {
        gradleVersion = properties("gradleVersion")
    }
}


allprojects {
    repositories {
        mavenCentral()
    }
}

subprojects {
    if (project.name != "tapestry") {
        version = "203." + (System.getenv("BUILD_NUMBER").takeIf { !it.isNullOrEmpty() } ?: "0")

        tasks {
            withType<JavaCompile> {
                sourceCompatibility = "11"
                targetCompatibility = "11"
            }
        }
    }
}
