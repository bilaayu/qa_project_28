plugins {
    java
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.seleniumhq.selenium:selenium-java:4.21.0")

    testImplementation("org.testng:testng:7.7.1")

    implementation("org.apache.poi:poi-ooxml:5.2.3")
}

tasks.test {
    useTestNG()
}
