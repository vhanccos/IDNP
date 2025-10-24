# INTEGRANTES

- Carrasco Choque Arles Melvin
- Hancco Soncco Vladimir Jaward

# EXPLICACION

El ejemplo define un conjunto de pestañas (Tabs) usando `TabRow` y una variable de estado:

```kotlin
var selectedTabIndex by remember { mutableStateOf(0) }
```

Esta variable indica cuál tab está activo.
Cuando el usuario pulsa una pestaña, `selectedTabIndex` cambia, y **Compose recompone solo el contenido asociado al tab seleccionado**:

```kotlin
when (selectedTabIndex) {
    0 -> ListaCursosA()
    1 -> ListaCursosB()
}
```

Cada `ListaCursosA()` y `ListaCursosB()` es un composable independiente con su propia `LazyColumn`.
En los logs (`Log.d`), se imprime un mensaje solo cuando esa pantalla se compone, lo que permite verificar **qué tabs están siendo renderizados realmente**.

Si revisas Logcat mientras cambias de pestaña, verás:

```
Renderizando TAB 1
Renderizando TAB 2
```

Esto demuestra que **Compose solo crea y muestra el contenido del tab actual**, y el otro **no se mantiene en memoria ni se renderiza en segundo plano**.

### ❓Respuesta a la pregunta clave

> **¿Si tengo 2 tabs, estoy por defecto en el tab 1, el tab 2 se está renderizando?**

**No.**
En Jetpack Compose, **solo se renderiza el tab visible**.
El contenido del tab 2 **no se compone ni ocupa recursos** hasta que el usuario lo selecciona.
Cuando cambias de tab, Compose destruye (descarta) el contenido anterior y **compone dinámicamente** el nuevo.
