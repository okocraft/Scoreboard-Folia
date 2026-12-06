plugins {
    `java-library`
    alias(libs.plugins.jcommon)
    alias(libs.plugins.paperweight.userdev)
}

repositories {
    mavenCentral()
}

jdk { release = 25 }

dependencies {
    paperweight.paperDevBundle(libs.versions.paper.get())
    implementation(files(rootDir.resolve("libs/Scoreboard-5.0.jar")))
}
