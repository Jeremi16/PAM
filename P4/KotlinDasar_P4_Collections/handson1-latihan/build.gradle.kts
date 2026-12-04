plugins {
    kotlin("jvm")
    application
}

application {
    // Supaya latihan bisa dijalankan dari terminal:
    //   ./gradlew :handson1-latihan:run      (Windows: .\gradlew.bat :handson1-latihan:run)
    mainClass.set("LatihanKt")
}
