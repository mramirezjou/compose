# Guia ràpida per a l'exposició a classe (Mer Ramirez Jou)

## Exercici 6: Calculadora (`Exercici6Screen.kt`)

### Què explicar (Part A i B)
- **Estructura:** Un `Column(Modifier.fillMaxSize())` amb 4 `Row` dins. Cada `Row` té `Modifier.weight(1f).fillMaxWidth()`. Dins de cada `Row` hi ha 4 `Box` amb `Modifier.weight(1f).fillMaxHeight()` i `contentAlignment = Alignment.Center`.
- **Per què `weight(1f)`?** Reparteix l'espai disponible a parts iguals (25% d'alçada per fila i 25% d'amplada per columna) tant en **vertical** com en **horitzontal** sense hardcodejar mides en `dp`.
- **Com es tria el color?** `if (colIndex == rowItems.lastIndex) Red else Navy`. Les 3 primeres columnes són `Navy` i la 4a (`colIndex == 3`) és `Red`.
- **Què passaria si...**
  - *...treus `weight(1f)` d'una `Row`?* Aquella fila ocuparia només l'alçada del text (`wrapContentHeight`) i les altres 3 es repartirien la resta.
  - *...canvies `weight(1f)` a `weight(2f)` a la 4a columna?* La columna dels operadors ocuparia el doble d'amplada que cadascuna de les altres tres (2/5 parts del total).
  - *...treus `contentAlignment = Alignment.Center` del `Box`?* Els números i símbols quedarien enganxats a dalt a l'esquerra (`TopStart`).

### Possibles modificacions en directe (Part C — sense IA)
1. **Afegir una fila superior de pantalla de resultat (`0`) o botó `C` (Clear):** Afegir un `Text` o `Box` a sobre del bucle `calculatorRows` dins del `Column` (p. ex. amb `weight(1f)` o alçada fixa) o afegir una nova llista dins `calculatorRows`.
2. **Fer els botons clicables:** Canviar `Box` per `Button` o afegir `.clickable { ... }` al `Box` i guardar l'expressió en un `remember { mutableStateOf("") }`.
3. **Canviar l'ordre de modificadors:** Recorda que `Modifier.background(...)` abans de `padding(...)` pinta també el marge; després del `padding`, només pinta l'interior.

---

## Exercici 23: Scaffold (`Exercici23Screen.kt`)

### Què explicar (Part A i B)
- **Què és `Scaffold`?** És el component de Material 3 que implementa l'esquelet estàndard d'una pantalla Android (barra superior, barra inferior, botó flotant, snackbar/drawer i contingut central) coordinant els espais automàticament.
- **Slots utilitzats:**
  - `topBar`: `TopAppBar` amb `TopAppBarDefaults.topAppBarColors(containerColor = Blue, titleContentColor = White)` i títol `"TopAppBar"`.
  - `bottomBar`: `BottomAppBar(containerColor = Gray, contentColor = White, contentPadding = PaddingValues(8.dp))` amb `Text("BottomAppBar")` alineat a l'esquerra.
  - `floatingActionButton`: `FloatingActionButton(onClick = {}, shape = CircleShape, containerColor = Fuchsia, contentColor = White)` amb `Text("FAB")`.
  - `content`: rep `innerPadding: PaddingValues` i l'aplica al `Box` principal (`Modifier.fillMaxSize().padding(innerPadding).background(Green)`).
- **Què passaria si...**
  - *...no apliques `padding(innerPadding)` al `Box` del contingut?* El `Text("Content")` quedaria amagat sota la `TopAppBar`.
  - *...treus `shape = CircleShape` del `FloatingActionButton`?* En Material 3, el FAB per defecte té forma de quadrat arrodonit (`RoundedCornerShape(16.dp)`), no cercle perfecte.
  - *...canvies `floatingActionButtonPosition` a `FabPosition.Center`?* El FAB passaria de baix a la dreta (`End`, valor per defecte) a baix al centre.

### Possibles modificacions en directe (Part C — sense IA)
1. **Fer que en prémer el FAB canviï un comptador al `Content`:**
   `var count by remember { mutableIntStateOf(0) }` -> `onClick = { count++ }` -> `Text("Content: $count")`.
2. **Afegir un icona o botó d'acció a la `TopAppBar`:** Usar el paràmetre `actions = { IconButton(...) { ... } }` o `navigationIcon = { ... }`.
3. **Mostrar un `Snackbar` en prémer el FAB:** Crear `val snackbarHostState = remember { SnackbarHostState() }` + `val scope = rememberCoroutineScope()`, passar `snackbarHost = { SnackbarHost(snackbarHostState) }` al `Scaffold` i cridar `scope.launch { snackbarHostState.showSnackbar("...") }`.
