plugins {
	java
	alias(libs.plugins.shadow)
	alias(libs.plugins.run.paper)
}

version = providers.gradleProperty("plugin_version").get()
group = providers.gradleProperty("maven_group").get()
description = "Minimal /sethome and /home plugin for Paper and Folia."

java.toolchain.languageVersion = JavaLanguageVersion.of(25)

repositories {
	maven {
		name = "papermc"
		url = uri("https://repo.papermc.io/repository/maven-public/")
	}

	mavenCentral()
}

dependencies {
	compileOnly(libs.paper.api)

	// Bundled into the shaded jar.
	implementation(libs.sqlite.jdbc)

	testImplementation(platform(libs.junit.bom))
	testImplementation(libs.junit.jupiter)
	testImplementation(libs.paper.api)
	testRuntimeOnly(libs.junit.platform.launcher)
}

tasks.withType<JavaCompile>().configureEach {
	options.release = 25
	options.encoding = "UTF-8"
	options.compilerArgs.add("-Xlint:all")
}

tasks.test {
	useJUnitPlatform()
}

tasks.runServer {
	minecraftVersion(libs.versions.minecraft.get())
}

tasks.processResources {
	val pluginProperties = mapOf(
		"version" to project.version.toString(),
		"description" to project.description.orEmpty(),
	)
	inputs.properties(pluginProperties)
	filesMatching("plugin.yml") {
		// plugin.yml uses ${project.version} and ${project.description}.
		expand("project" to pluginProperties)
	}
}

tasks.jar {
	enabled = false
}

tasks.shadowJar {
	archiveClassifier.set("")
	filesMatching("META-INF/services/**") {
		duplicatesStrategy = DuplicatesStrategy.INCLUDE
	}
	mergeServiceFiles()
	exclude("META-INF/*.SF", "META-INF/*.DSA", "META-INF/*.RSA", "module-info.class")
	// No relocation and no minimize: sqlite-jdbc's native library is bound to the org.sqlite class names.
}

tasks.assemble {
	dependsOn(tasks.shadowJar)
}
