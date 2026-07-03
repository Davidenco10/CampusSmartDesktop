import org.jetbrains.compose.desktop.application.dsl.TargetFormat

// CampusSmart Desktop: app Windows nativa con Compose for Desktop.
// Stessa architettura della versione Android (MVVM + StateFlow + Room),
// ma compilata per la JVM e impacchettata come installer .msi.
plugins {
    kotlin("jvm") version "2.0.20"
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.20"
    id("org.jetbrains.compose") version "1.7.0"
    id("com.google.devtools.ksp") version "2.0.20-1.0.25"
}

group = "com.davide"
version = "1.0.0"

kotlin {
    jvmToolchain(17)
}

dependencies {
    // Compose for Desktop (Windows/macOS/Linux) + Material Design 3 + icone
    implementation(compose.desktop.currentOs)
    implementation(compose.material3)
    implementation(compose.materialIconsExtended)

    // Integrazione coroutine con il loop grafico desktop (Swing/AWT)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-swing:1.8.1")

    // Room in versione Kotlin Multiplatform: funziona anche su JVM desktop.
    // sqlite-bundled include il motore SQLite gia' compilato per Windows.
    implementation("androidx.room:room-runtime:2.7.1")
    implementation("androidx.sqlite:sqlite-bundled:2.5.1")
    ksp("androidx.room:room-compiler:2.7.1")
}

compose.desktop {
    application {
        mainClass = "com.davide.campussmart.MainKt"

        nativeDistributions {
            // Formato di distribuzione: installer MSI per Windows
            targetFormats(TargetFormat.Msi)

            packageName = "CampusSmart"
            packageVersion = "1.0.0"
            description = "CampusSmart - Gestione aule, prenotazioni e sensori"
            vendor = "Davide"

            windows {
                // Voce nel menu Start e collegamento sul desktop
                menu = true
                menuGroup = "CampusSmart"
                shortcut = true

                // GUID fisso: permette ai futuri MSI (con packageVersion
                // maggiore) di installarsi SOPRA la versione precedente
                // come aggiornamento, senza disinstallare a mano.
                upgradeUuid = "3748E920-37B5-4AA9-A1AE-1E0F345A327C"

                // Icona dell'app nell'installer e nel collegamento
                iconFile.set(project.file("icona/campussmart.ico"))
            }
        }
    }
}
