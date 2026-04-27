package com.example.construiruideaplicacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CafeinaCounterApp()
        }
    }
}

@Composable
fun CafeinaCounterApp() {
    // El estado vive aquí (fuente de verdad)
    var contador by remember { mutableIntStateOf(0) }

    CounterScreen(
        count = contador,
        onIncrement = { contador++ },
        onReset = { contador = 0 }
    )
}

@Composable
fun CounterScreen(count: Int, onIncrement: () -> Unit, onReset: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Tazas de café: $count", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            // El botón se deshabilita automáticamente si llegamos a 10
            Button(
                onClick = onIncrement,
                enabled = count < 10
            ) {
                Text("Añadir taza")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = onReset) { Text("Reiniciar") }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mensaje de advertencia cuando se alcanza el límite
        if (count >= 10) {
            Text(
                text = "¡Alerta! Has alcanzado el límite de 10 tazas. ¡No bebas más cafeína!",
                color = Color.Red,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}