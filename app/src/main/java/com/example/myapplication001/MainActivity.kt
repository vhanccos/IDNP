// File: MainActivity.kt
package com.example.myapplication001

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

// ---------- MODELO DE DATOS ----------
data class Curso(
    val id: Int,
    val nombre: String,
    val descripcion: String
)

// ---------- ACTIVIDAD PRINCIPAL ----------
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

// ---------- PANTALLA PRINCIPAL CON MENÚ ----------
@Composable
fun MainScreen() {
    var selectedScreen by remember { mutableStateOf(0) } // 0 = mutableList, 1 = stateList
    val screens = listOf("MutableList", "StateList (Corregida)")

    Row(modifier = Modifier.fillMaxSize()) {

        // ---------- MENÚ LATERAL IZQUIERDO ----------
        Column(
            modifier = Modifier
                .width(180.dp)
                .fillMaxHeight()
                .background(Color(0xFFEEEEEE))
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Menú",
                style = MaterialTheme.typography.titleMedium,
                color = Color.Black
            )
            Divider()

            screens.forEachIndexed { index, label ->
                Button(
                    onClick = { selectedScreen = index },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedScreen == index)
                            Color(0xFF448AFF) else Color(0xFFB0BEC5)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(label)
                }
            }
        }

        // ---------- CONTENIDO PRINCIPAL ----------
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            when (selectedScreen) {
                0 -> ListaMutableScreen()
                1 -> ListaStateScreen()
            }
        }
    }
}

// ---------- VERSIÓN INCORRECTA (mutableListOf, sin recomposición) ----------
@Composable
fun ListaMutableScreen() {
    val context = LocalContext.current

    var nombreCurso by remember { mutableStateOf("") }
    var idCurso by remember { mutableStateOf("") }

    // ❌ No observable
    val cursos = remember {
        mutableListOf<Curso>().apply {
            for (i in 1..100) {
                add(Curso(i, "Nombre $i", "Descripcion $i"))
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {

        Text("Versión sin estado observable", color = Color.Red)

        OutlinedTextField(
            label = { Text("Id") },
            value = idCurso,
            onValueChange = { idCurso = it },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            label = { Text("Nombre del curso") },
            value = nombreCurso,
            onValueChange = { nombreCurso = it },
            modifier = Modifier.fillMaxWidth()
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    val index = idCurso.toIntOrNull()?.minus(1)
                    if (index != null && index in cursos.indices) {
                        var curso = cursos[index]
                        curso = curso.copy(nombre = nombreCurso)
                        cursos[index] = curso
                        Toast.makeText(context, "Curso modificado (no visible)", Toast.LENGTH_SHORT).show()
                    }
                }
            ) {
                Text("Modificar")
            }

            Button(onClick = {
                cursos.forEach {
                    Log.d("ComposeTest", "Item: ${it.id} ${it.nombre}")
                }
            }) {
                Text("Ver Lista (Logcat)")
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            items(cursos) {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .background(Color.LightGray)
                        .padding(8.dp),
                    text = "Item -> ${it.id} | ${it.nombre} | ${it.descripcion}"
                )
            }
        }
    }
}

// ---------- VERSIÓN CORRECTA (mutableStateListOf, reactiva) ----------
@Composable
fun ListaStateScreen() {
    val context = LocalContext.current

    var nombreCurso by remember { mutableStateOf("") }
    var idCurso by remember { mutableStateOf("") }

    // ✅ Observable: recomposición automática
    val cursos = remember {
        mutableStateListOf<Curso>().apply {
            for (i in 1..100) {
                add(Curso(i, "Nombre $i", "Descripcion $i"))
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {

        Text("Versión con estado observable", color = Color(0xFF2E7D32))

        OutlinedTextField(
            label = { Text("Id") },
            value = idCurso,
            onValueChange = { idCurso = it },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            label = { Text("Nombre del curso") },
            value = nombreCurso,
            onValueChange = { nombreCurso = it },
            modifier = Modifier.fillMaxWidth()
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    val index = idCurso.toIntOrNull()?.minus(1)
                    if (index != null && index in cursos.indices) {
                        cursos[index] = cursos[index].copy(nombre = nombreCurso)
                        Toast.makeText(context, "Curso modificado", Toast.LENGTH_SHORT).show()
                    }
                }
            ) {
                Text("Modificar")
            }

            Button(onClick = {
                cursos.forEach {
                    Log.d("ComposeTest", "Item: ${it.id} ${it.nombre}")
                }
            }) {
                Text("Ver Lista (Logcat)")
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            items(cursos) {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .background(Color(0xFFD0F0C0))
                        .padding(8.dp),
                    text = "Item -> ${it.id} | ${it.nombre} | ${it.descripcion}"
                )
            }
        }
    }
}