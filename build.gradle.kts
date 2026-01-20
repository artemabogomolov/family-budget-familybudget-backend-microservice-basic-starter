import info.solidsoft.gradle.pitest.PitestTask

project.group = "ru.bogomolov.familybudget.starters"

project.version = "1.0.0"

plugins.apply("common-lib-build-plugin")
plugins.apply("spring-boot-starter-build-plugin")
plugins.apply("spring-boot-jpa-plugin")

buildscript {
  dependencies {
    classpath("ru.bogomolov.build-plugins:build-plugins:1.0.0")
  }
  repositories {
    mavenLocal()
    mavenCentral()
    gradlePluginPortal()
  }
}

/*configurations.testImplementation {
    exclude("net.bytebuddy")
    exclude("org.mockito")
}*/
val sqlLibVersion: String by project
dependencies {
  "api"("org.springframework.boot:spring-boot-starter-web")
  "api"("org.postgresql:postgresql")
  "api"("org.springframework.amqp:spring-rabbit")

  "api"("ru.bogomolov.familybudget.libs:sql-lib:$sqlLibVersion")

  "compileOnly"("org.springframework.boot:spring-boot-autoconfigure-processor")

  "testImplementation"("org.springframework.boot:spring-boot-starter-test")
  "testImplementation"("org.springframework.boot:spring-boot-starter-amqp-test")
  "testImplementation"("com.h2database:h2")
  "testImplementation"("ru.bogomolov.familybudget.libs:sql-lib:$sqlLibVersion")
}
tasks.getByName("test", Test::class) {
  environment["DATABASE_URL"] = "jdbc:h2:mem:test"
  environment["DATABASE_USERNAME"] = "sa"
  environment["DATABASE_PASSWORD"] = "sa"
}
tasks.getByName("pitest", PitestTask::class) {
  enabled = false
}