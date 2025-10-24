// File: MainActivity.kt
package com.example.myapplication001

import android.os.Bundle
import android.util.Log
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
import androidx.compose.ui.unit.dp

data class Curso(val id: Int, val nombre: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TabSampleScreen()
            }
        }
    }
}

@Composable
fun TabSampleScreen() {
    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Lista A", "Lista B")

    Column(modifier = Modifier.fillMaxSize()) {

        // ---------- TABS SUPERIORES ----------
        TabRow(selectedTabIndex = selectedTabIndex) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = {
                        selectedTabIndex = index
                        Log.d("ComposeTab", "Cambiando a tab: $index")
                    },
                    text = { Text(title) }
                )
            }
        }

        // ---------- CONTENIDO DE TAB ----------
        when (selectedTabIndex) {
            0 -> ListaCursosA()
            1 -> ListaCursosB()
        }
    }
}

// ---------- TAB 1 ----------
@Composable
fun ListaCursosA() {
    val cursos = remember {
        (1..20).map { Curso(it, "Curso A$it") }
    }

    Log.d("ComposeTab", "Renderizando TAB 1")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD))
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(cursos) { curso ->
            Text(
                text = "ID: ${curso.id} | ${curso.nombre}",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .background(Color(0xFFBBDEFB))
            )
        }
    }
}

// ---------- TAB 2 ----------
@Composable
fun ListaCursosB() {
    val cursos = remember {
        (1..20).map { Curso(it, "Curso B$it") }
    }

    Log.d("ComposeTab", "Renderizando TAB 2")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(cursos) { curso ->
            Text(
                text = "ID: ${curso.id} | ${curso.nombre}",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .background(Color(0xFFA5D6A7))
            )
        }
    }
}
