plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    // DEPENDENCIA DE JAVA PERSISTENCE API (JPA) E HIBERNATE
    // Se utiliza la versión de Jakarta (3.1.0) para Java 17/Jakarta EE
    implementation ("org.hibernate.orm:hibernate-core:6.4.4.Final")
    implementation ("jakarta.persistence:jakarta.persistence-api:3.1.0")

    // DEPENDENCIA DEL DRIVER DE MYSQL
    // Conector JDBC para MySQL
    implementation ("mysql:mysql-connector-java:8.0.33")

    // DEPENDENCIA DE LOMBOK
    // 'compileOnly' es el equivalente a 'provided' en Maven,
    // se usa solo en tiempo de compilación.
    compileOnly ("org.projectlombok:lombok:1.18.30")
    // 'annotationProcessor' es necesario para que Lombok funcione correctamente.
    annotationProcessor ("org.projectlombok:lombok:1.18.30")

    // DEPENDENCIA PARA TESTS (Opcional, pero recomendada)
    testImplementation ("org.junit.jupiter:junit-jupiter-api:5.10.1")
    testRuntimeOnly ("org.junit.jupiter:junit-jupiter-engine:5.10.1")
}

tasks.test {
    useJUnitPlatform()
}