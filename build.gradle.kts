plugins {
	id("net.fabricmc.fabric-loom")
	`maven-publish`
}

version = providers.gradleProperty("mod_version").get()
group = providers.gradleProperty("maven_group").get()

val modId = providers.gradleProperty("mod_id").get()
val modName = providers.gradleProperty("mod_name").get()

// Loader version
val minecraftVersion = providers.gradleProperty("minecraft_version").get()
val loaderVersion = providers.gradleProperty("loader_version").get()
val fabricApiVersion = providers.gradleProperty("fabric_api_version").get()

base {
    archivesName.set("${modName}-fabric-${minecraftVersion}")

    libsDirectory.set(file("${projectDir}/target"))
}

repositories {

}

loom {
	splitEnvironmentSourceSets()

	mods {
		register(modId) {
			sourceSet(sourceSets.main.get())
			sourceSet(sourceSets.getByName("client"))
		}
	}
}

dependencies {
	minecraft("com.mojang:minecraft:${minecraftVersion}")
	implementation("net.fabricmc:fabric-loader:${loaderVersion}")
	implementation("net.fabricmc.fabric-api:fabric-api:${fabricApiVersion}")
}

tasks.processResources {
	inputs.property("mod_id", modId)
	inputs.property("version", version)
	inputs.property("mod_name", modName)
	inputs.property("loader_version", loaderVersion)
	inputs.property("minecraft_version", minecraftVersion)

	filesMatching("fabric.mod.json") {
		expand(
            "mod_id" to modId,
            "version" to version,
            "mod_name" to modName,
            "loader_version" to loaderVersion,
            "minecraft_version" to minecraftVersion
        )
	}
}

tasks.withType<JavaCompile>().configureEach {
	options.release = 25
}

java {
	withSourcesJar()

	sourceCompatibility = JavaVersion.VERSION_25
	targetCompatibility = JavaVersion.VERSION_25
}

tasks.jar {
	inputs.property("projectName", project.name)

	from("LICENSE") {
		rename { "${it}_${project.name}" }
	}
}

publishing {
	publications {
		register<MavenPublication>("mavenJava") {
			from(components["java"])
		}
	}

	repositories {

	}
}
