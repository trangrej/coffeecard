plugins {
    id("java")
    application
}

dependencies {
    // We only need legacy for tests (characterization)
    testImplementation(project(":legacy"))

    // JUnit 5
    testImplementation(platform("org.junit:junit-bom:5.10.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    // Mockito
    testImplementation("org.mockito:mockito-core:5.11.0")
    testImplementation("org.mockito:mockito-junit-jupiter:5.11.0")
}

application {
    // Optional entrypoint, prints a message
    mainClass.set("com.example.coffeecard.Main")
}
