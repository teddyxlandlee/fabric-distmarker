plugins {
    id("java")
    `maven-publish`
}

group = "xland.mcmodbridge"
version = "0.1.0"

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    // Fabric uses 1.8
    sourceCompatibility = "1.8"
    targetCompatibility = "1.8"
}

publishing {
    repositories {
        mavenLocal()
    }

    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
