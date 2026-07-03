# CampusSmart Desktop — App Windows nativa (installer .msi)

Versione desktop di CampusSmart, costruita con **Compose for Desktop**
(Compose Multiplatform di JetBrains): stessa architettura MVVM, stessi
StateFlow, stesso database Room della versione Android, ma compilata per
Windows e distribuita come **installer .msi con la Java Runtime inclusa**
(chi installa non deve avere Java sul PC).

## Struttura del progetto

```
CampusSmartDesktop/
├── .github/workflows/build.yml   ← Fabbrica automatica MSI (runner Windows)
├── settings.gradle.kts
├── build.gradle.kts              ← Plugin, dipendenze e configurazione MSI
├── gradle.properties
├── icona/campussmart.ico         ← Icona dell'installer e del collegamento
└── src/main/
    ├── resources/icona.png       ← Icona della finestra dell'app
    └── kotlin/com/davide/campussmart/
        ├── Main.kt               ← Punto di ingresso: crea finestra e ViewModel
        ├── data/                 ← MODEL: identico alla versione Android
        │   ├── Aula.kt, Prenotazione.kt, AulaDao.kt, PrenotazioneDao.kt
        │   ├── CampusDatabase.kt ← Unica differenza: builder JVM, file in home
        │   └── CampusRepository.kt
        ├── sensori/SimulatoreSensore.kt   ← Identico
        └── ui/
            ├── CampusViewModel.kt← Identico, ma con CoroutineScope proprio
            ├── theme/            ← Identico (senza colori dinamici Android)
            └── schermate/        ← Identici, tranne SchermataPrincipale:
                                     su desktop i tre pannelli sono affiancati
                                     in colonne, come l'originale Swing
```

## Come ottenere l'installer MSI

1. Crea un **nuovo** repository su GitHub (separato da quello Android).
2. Carica tutto il contenuto di questa cartella mantenendo la struttura.
   Come per l'altro progetto: se la cartella nascosta `.github` non viene
   caricata dal sito, crea il file a mano con **Add file → Create new file**
   e come nome `.github/workflows/build.yml`.
3. Al primo push su `main` la build parte da sola sulla scheda **Actions**
   (runner Windows: la prima volta impiega circa 10-15 minuti).
4. A build finita, scarica l'Artifact **CampusSmart-Windows-MSI**: dentro
   lo zip c'e' `CampusSmart-1.0.0.msi`.
5. Doppio clic sull'MSI per installare: l'app compare nel menu Start e con
   un collegamento, come un normale programma Windows.

## Note importanti

- **SmartScreen**: al primo avvio dell'installer Windows mostrera' l'avviso
  "PC protetto da Windows" perche' l'MSI non e' firmato con un certificato
  a pagamento. Clicca "Ulteriori informazioni" → "Esegui comunque".
  E' lo stesso concetto delle "origini sconosciute" su Android.
- **Dati**: il database e' salvato in `C:\Users\<utente>\.campussmart\`
  e sopravvive ad aggiornamenti e disinstallazione dell'app.
- **Aggiornamenti**: grazie all'`upgradeUuid` fisso in `build.gradle.kts`,
  un MSI con `packageVersion` piu' alta (es. 1.0.1) si installa sopra la
  versione precedente. Ricorda di aumentare la versione a ogni release.
- **Dimensione**: l'MSI pesa intorno ai 60-80 MB perche' include la Java
  Runtime completa: e' il prezzo per non richiedere Java installato.
