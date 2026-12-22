plugins {
	id("com.github.ben-manes.versions") version "0.51.0"
	id("com.diffplug.spotless") version "8.2.1"
	application
}

group = "hexlet.code"
version = "1.0-SNAPSHOT"

application {
	mainClass.set("hexlet.code.Application")
}

repositories {
	mavenCentral()
}

dependencies {

}

tasks.named<JavaExec>("run") {
	standardInput = System.`in`
}

tasks.test {

}
spotless {
	format("misc") {
		target("*.gradle", "*.gradle.kts", ".gitattributes", ".gitignore")
		trimTrailingWhitespace()
		leadingSpacesToTabs()
		endWithNewline()
	}

	java {
		importOrder()
		removeUnusedImports()
		googleJavaFormat().aosp()
		formatAnnotations()
		leadingTabsToSpaces(4)
	}
}
