package com.example.cafeteraejercicio1.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val CICLOS_REQUERIDOS = 5

@Composable
fun CafeteraScreen() {
    var ciclos by remember { mutableStateOf(0) }
    val completado = ciclos >= CICLOS_REQUERIDOS

    if (completado) {
        PantallaCompletado(
            ciclosRealizados = ciclos,
            onReiniciar = { ciclos = 0 }
        )
    } else {
        PantallaPrincipal(
            ciclos = ciclos,
            onIniciarCiclo = { ciclos++ }
        )
    }
}

@Composable
fun PantallaPrincipal(
    ciclos: Int,
    onIniciarCiclo: () -> Unit
) {
    val mensaje = when (ciclos) {
        0 -> "Estado: sin iniciar."
        in 1..2 -> "Estado: temperatura inicial detectada."
        in 3..4 -> "Estado: temperatura en ascenso."
        else -> "Estado: temperatura en ascenso."
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Icon(
            imageVector = Icons.Default.Coffee,
            contentDescription = "Cafetera",
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Calentando la cafetera...",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = mensaje,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onIniciarCiclo,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Iniciar ciclo de calentamiento")
        }
    }
}

@Composable
fun PantallaCompletado(
    ciclosRealizados: Int,
    onReiniciar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Icon(
            imageVector = Icons.Default.Coffee,
            contentDescription = "Cafetera lista",
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Proceso completado. Ciclos realizados: $ciclosRealizados.",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onReiniciar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reiniciar")
        }
    }
}