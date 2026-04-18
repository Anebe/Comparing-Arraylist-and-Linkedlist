
plugins {
    id("java")
    id("application")
}

group = "com.gabriel"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}
application {
    // Se a sua classe Main não tiver pacote (estiver na raiz da pasta java), fica assim:
    mainClass.set("com.gabriel.Main")

    // ATENÇÃO: Se ela estiver dentro de um pacote, você precisa colocar o caminho completo.
    // Exemplo: mainClass.set("com.gabriel.Main")
}