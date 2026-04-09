plugins {
    application
    id("org.openjfx.javafxplugin") version "0.1.0"
}

group = "org.example"
version = "1.0"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

javafx {
    version = "17.0.14"
    modules = listOf("javafx.controls")
}

dependencies {
}

application {
    // По умолчанию — консольное приложение
    mainClass.set("console.ConsoleApp")
}

// Запуск JavaFX GUI
tasks.register<JavaExec>("runGui") {
    group = "application"
    description = "Запуск JavaFX GUI"
    mainClass.set("gui.WindowApp")
    classpath = sourceSets["main"].runtimeClasspath

    // 🔥 ВАЖНО: добавляем JavaFX модули вручную
    jvmArgs = listOf(
        "--module-path", configurations.runtimeClasspath.get().asPath,
        "--add-modules", "javafx.controls"
    )
}
