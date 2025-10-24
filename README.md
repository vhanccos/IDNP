# INTEGRANTES

- Carrasco Choque Arles Melvin
- Hancco Soncco Vladimir Jaward

# EXPLICACION

En este ejemplo se muestran **dos formas de manejar listas en Jetpack Compose**, dentro de una misma aplicación.
La interfaz está dividida en dos partes: un **menú lateral** y un **área de contenido** que cambia según la opción seleccionada.

### 🧭 Menú lateral

A la izquierda hay un **menú flotante** creado con un `Column` que contiene botones.
Cada botón cambia el valor de `selectedScreen`, una variable de estado (`remember { mutableStateOf(0) }`) que indica qué pantalla se debe mostrar.
Cuando el usuario pulsa un botón, Compose vuelve a componer el contenido de la derecha mostrando la vista correspondiente.

---

### 📋 Pantalla 1: `ListaMutableScreen()`

Esta versión usa:

```kotlin
val cursos = remember { mutableListOf<Curso>() }
```

Aquí `mutableListOf()` crea una lista común de Kotlin, **no observable**.
Aunque se modifiquen elementos, Compose no detecta los cambios porque la referencia de la lista sigue siendo la misma.
Por eso, al presionar “Modificar”, el curso se cambia internamente, pero la interfaz **no se actualiza visualmente**.
Solo se ve el cambio si se vuelve a componer toda la pantalla o se revisa el log con “Ver Lista (Logcat)”.

---

### ✅ Pantalla 2: `ListaStateScreen()`

En esta versión se usa:

```kotlin
val cursos = remember { mutableStateListOf<Curso>() }
```

`mutableStateListOf()` crea una lista **reactiva**.
Cuando se cambia un elemento (por ejemplo, `cursos[index] = nuevoCurso`), Compose detecta el cambio y **recompone automáticamente** el ítem visible dentro del `LazyColumn`.
De esta forma, al presionar “Modificar”, el cambio se refleja **de inmediato** en pantalla sin hacer scroll ni recargar.

### 💡 En resumen

- El menú permite alternar entre ambas versiones.
- La primera demuestra un manejo de lista no observable (`mutableListOf`).
- La segunda muestra la forma correcta y reactiva (`mutableStateListOf`).
- El ejemplo ilustra cómo Jetpack Compose **necesita estados observables** para actualizar la interfaz cuando cambian los datos.
