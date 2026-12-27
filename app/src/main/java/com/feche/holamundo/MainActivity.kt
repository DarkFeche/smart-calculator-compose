package com.feche.holamundo // Dejá tu package original

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalculadoraProScreen()
                }
            }
        }
    }
}

// 1. Enum para definir operaciones de forma segura (evita errores de texto)
enum class Operacion(val simbolo: String) {
    SUMA("+"),
    RESTA("-"),
    MULTIPLICACION("×"),
    DIVISION("÷")
}

@Composable
fun CalculadoraProScreen() {
    // 2. Estado de la pantalla
    var numero1 by remember { mutableStateOf("") }
    var numero2 by remember { mutableStateOf("") }
    var operacionSeleccionada by remember { mutableStateOf(Operacion.SUMA) }
    var resultado by remember { mutableStateOf("--") }
    var mensajeError by remember { mutableStateOf<String?>(null) }

    // Lista reactiva para el historial
    val historial = remember { mutableStateListOf<String>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Smart Calculator",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 16.dp, bottom = 16.dp)
        )

        // Entradas numéricas
        OutlinedTextField(
            value = numero1,
            onValueChange = {
                numero1 = it
                mensajeError = null // Limpia el error al escribir
            },
            label = { Text("Primer número") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = numero2,
            onValueChange = {
                numero2 = it
                mensajeError = null
            },
            label = { Text("Segundo número") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            isError = mensajeError != null,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 3. Selector de operaciones en fila (Row)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Operacion.entries.forEach { op ->
                val seleccionada = op == operacionSeleccionada
                FilterChip(
                    selected = seleccionada,
                    onClick = {
                        operacionSeleccionada = op
                        mensajeError = null
                    },
                    label = {
                        Text(
                            text = op.simbolo,
                            fontSize = 18.sp,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        )
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Mensaje de error visual (solo se dibuja si hay error)
        if (mensajeError != null) {
            Text(
                text = mensajeError!!,
                color = MaterialTheme.colorScheme.error,
                fontSize = 14.sp,
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(top = 6.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 4. Botones de acción (Calcular + Limpiar)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = {
                    numero1 = ""
                    numero2 = ""
                    resultado = "--"
                    mensajeError = null
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Limpiar")
            }

            Button(
                onClick = {
                    val n1 = numero1.toDoubleOrNull()
                    val n2 = numero2.toDoubleOrNull()

                    if (n1 == null || n2 == null) {
                        mensajeError = "Ingresá dos números válidos."
                        return@Button
                    }

                    if (operacionSeleccionada == Operacion.DIVISION && n2 == 0.0) {
                        mensajeError = "No se puede dividir por cero."
                        return@Button
                    }

                    val calculo = when (operacionSeleccionada) {
                        Operacion.SUMA -> n1 + n2
                        Operacion.RESTA -> n1 - n2
                        Operacion.MULTIPLICACION -> n1 * n2
                        Operacion.DIVISION -> n1 / n2
                    }

                    // Formateamos para quitar ".0" si es un entero
                    val resFormateado = if (calculo % 1.0 == 0.0) {
                        calculo.toLong().toString()
                    } else {
                        "%.2f".format(calculo)
                    }

                    resultado = resFormateado
                    // Agregamos al principio del historial
                    historial.add(0, "$numero1 ${operacionSeleccionada.simbolo} $numero2 = $resFormateado")
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Calcular")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Tarjeta de resultado destacado
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "RESULTADO", fontSize = 12.sp)
                Text(
                    text = resultado,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 5. Encabezado e Historial con LazyColumn
        if (historial.isNotEmpty()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Historial reciente",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                TextButton(onClick = { historial.clear() }) {
                    Text("Borrar")
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(historial) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Text(
                            text = item,
                            modifier = Modifier.padding(12.dp),
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VistaPreviaPro() {
    MaterialTheme {
        CalculadoraProScreen()
    }
}