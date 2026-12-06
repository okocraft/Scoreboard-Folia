plugins {
    alias(libs.plugins.paperPlugin)
    // Applied in the modules: loaded here once, so that the modules share the plugin classes (and Spotless' build service)
    alias(libs.plugins.jcommon) apply false
    alias(libs.plugins.paperweight.userdev) apply false
}

// The version of the jar and of paper-plugin.yml carries the Minecraft version it is built for.
version = "${version}-mc${libs.versions.paper.get().replaceAfter(".build", "").removeSuffix(".build")}"

repositories {
    mavenCentral()
}

paperPlugin {
    paper(libs.paper.api)
    paperDescriptor()
    jarName = "Scoreboard-${project.version}"
}

dependencies {
    implementation(files(rootDir.resolve("libs/Scoreboard-5.0.jar")))
    implementation(projects.scoreboardFoliaPacketDisplay)
    implementation(projects.scoreboardFoliaPlaceholders)
}

runPaper.folia.registerTask {
    minecraftVersion(paperPlugin.minecraftVersion.get())
}
