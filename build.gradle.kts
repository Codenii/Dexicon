plugins { application }

java { toolchain { languageVersion.set(JavaLanguageVersion.of(25)) } }

repositories { mavenCentral() }

val osName: String = System.getProperty("os.name").lowercase()
val platform =
        when {
            osName.contains("win") -> "win"
            osName.contains("mac") -> "mac"
            osName.contains("linux") -> "linux"
            else -> throw GradleException("Unsupported OS: $osName")
        }

val javafxModules = listOf("javafx.controls", "javafx.fxml", "javafx.base", "javafx.graphics")

dependencies {
    val javafxVersion = "25"

    javafxModules.forEach {
        val module = it.replace(".", "-")
        implementation("org.openjfx:$module:$javafxVersion:$platform")
    }

    implementation("org.xerial:sqlite-jdbc:3.53.2.0")

    testImplementation("org.junit.jupiter:junit-jupiter-api:5.9.3")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.9.3")
}

application { mainClass.set("app.dexicon.app.App") }

tasks.named<JavaExec>("run") {
    val javafxJars = classpath.filter { it.name.startsWith("javafx") && it.name.endsWith(".jar") }

    classpath = classpath - javafxJars

    jvmArgs =
            listOf(
                    "--module-path",
                    javafxJars.joinToString(File.pathSeparator),
                    "--add-modules",
                    javafxModules.joinToString(","),
                    "--enable-native-access=javafx.graphics",
            )
}

tasks.test { useJUnitPlatform() }
