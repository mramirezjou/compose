# Exercicis de Jetpack Compose — Mer Ramirez Jou

Projecte d'Android Studio amb Jetpack Compose que implementa els **exercicis 6 (Calculadora)** i **23 (Scaffold: Top, Bottom i FAB)** integrats en una mateixa aplicació mitjançant **Navigation Compose**.

---

## a) Captures de les pantalles desenvolupades

> **Pendent d'afegir després d'executar a Android Studio:** desa les captures a la carpeta `screenshots/` amb els noms següents:

- **Exercici 6 — Calculadora (vertical i horitzontal):**
  `![Exercici 6](screenshots/exercici6.png)`
- **Exercici 23 — Scaffold (TopAppBar, BottomAppBar i FAB):**
  `![Exercici 23](screenshots/exercici23.png)`

---

## b) Estructura del codi i components Compose utilitzats

### Estructura del projecte
- `MainActivity.kt`: Punt d'entrada de l'aplicació. Organitza la pantalla principal amb un `Column` (`systemBarsPadding()` + `fillMaxSize()`) que conté el menú superior (`TopMenu`) i el contenidor de rutes (`NavigationHost`).
- `ui/navigation/NavigationConstants.kt`: Defineix les constants de les rutes (`EXERCICI_6` i `EXERCICI_23`).
- `ui/navigation/NavigationHost.kt`: Configura el `NavHost` amb les destinacions `composable(...)` per a cada exercici.
- `ui/screens/shared/TopMenu.kt`: Barra superior de navegació amb botons per commutar entre els dos exercicis conservant l'estat (`saveState = true`, `restoreState = true`, `launchSingleTop = true`).
- `ui/screens/Exercici6Screen.kt`: Implementació de l'Exercici 6 (Calculadora).
- `ui/screens/Exercici23Screen.kt`: Implementació de l'Exercici 23 (Scaffold).
- `ui/theme/Color.kt`: Paleta de colors proporcionada (`Navy`, `Red`, `White`, `Blue`, `Gray`, `Green`, `Black`, `Fuchsia`, etc.).

### Components Compose principals
- **Exercici 6 (Calculadora):** `Column`, `Row`, `Box`, `Text` i modificadors `fillMaxSize()`, `fillMaxWidth()`, `fillMaxHeight()`, `weight(1f)`, `background(...)`. La quadrícula de 4×4 reparteix l'espai de manera proporcional tant en vertical com en horitzontal gràcies a `Modifier.weight(1f)`.
- **Exercici 23 (Scaffold):** `Scaffold`, `TopAppBar`, `BottomAppBar`, `FloatingActionButton`, `Box`, `Text`, `CircleShape` i `innerPadding` per evitar que les barres superior i inferior tapin el contingut principal.
- **Navegació:** `rememberNavController()`, `NavHost`, `composable`, `currentBackStackEntryAsState()`.

---

## c) Parts del codi generades amb IA i modificacions realitzades

- **Base del projecte:** Clonat del repositori base del professor (`https://github.com/joancoll/Navigation.git`), que ja aportava `AppTheme`, `Color.kt`, `TopMenu` i `NavigationHost`.
- **Generat amb assistència d'IA:**
  - Generació inicial de les pantalles `Exercici6Screen.kt` (quadrícula 4×4 amb llista de files i color dinàmic per columna) i `Exercici23Screen.kt` (estructura `Scaffold` amb `TopAppBar`, `BottomAppBar` i `FloatingActionButton`).
  - Adaptació de `NavigationConstants.kt`, `NavigationHost.kt` i `TopMenu.kt` per passar de 4 layouts genèrics als 2 exercicis assignats.
- **Modificacions i ajustos:**
  - Substitució de l'estat manual `selectedButton` per `navController.currentBackStackEntryAsState()` a `TopMenu.kt` per mantenir sincronitzat el botó actiu encara que s'usi el botó enrere del sistema.
  - Ús exclusiu dels colors de `Color.kt` (`Navy`, `Red`, `Blue`, `Gray`, `Green`, `Fuchsia`, `White`, `Black`) seguint les especificacions de l'enunciat.
  - Eliminació dels fitxers de plantilla no utilitzats (`Layout1.kt`–`Layout4.kt`).

---

## d) Dificultats trobades i com s'han resolt

1. **Respectar les barres del `Scaffold` sense solapar el contingut (Exercici 23):**
   - *Problema:* Si el `Box` principal del `Scaffold` no aplica el `PaddingValues` que rep el `content`, la `TopAppBar` i la `BottomAppBar` tapen el text `"Content"`.
   - *Solució:* Aplicar `.padding(innerPadding)` abans o després de `.fillMaxSize()` al `Box` del contingut principal.
2. **Responsivitat de la calculadora en vertical i horitzontal (Exercici 6):**
   - *Problema:* Utilitzar mides fixes en `dp` trencaria el disseny en girar la pantalla.
   - *Solució:* Utilitzar `Modifier.weight(1f)` tant a les files (`Row` dins de `Column`) com a les cel·les (`Box` dins de `Row`), fent que les 16 cel·les s'adaptin automàticament a qualsevol mida de pantalla.
3. **Sincronització del botó actiu al menú de navegació:**
   - *Problema:* Si l'estat del botó seleccionat es guarda en una variable independent (`mutableIntStateOf`), pot quedar desincronitzat en navegar enrere.
   - *Solució:* Llegir directament `navController.currentBackStackEntryAsState()` dins de `TopMenu`.
