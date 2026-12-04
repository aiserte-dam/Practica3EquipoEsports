package com.example.pmdm_practica3_equipoesports.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

// ---------- FORMULARIO (Actividad 2) ----------
@Composable
fun FormularioJugador(
    onAnadirJugador: (nombre: String, nickname: String, rol: String, edad: Int, nivel: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    // rememberSaveable: los textos sobreviven al girar la pantalla
    var nombre by rememberSaveable { mutableStateOf("") }
    var nickname by rememberSaveable { mutableStateOf("") }
    var rol by rememberSaveable { mutableStateOf("") }
    var edad by rememberSaveable { mutableStateOf("") }     // se guarda como texto; se valida al pulsar
    var nivel by rememberSaveable { mutableStateOf("") }
    var mensajeError by rememberSaveable { mutableStateOf<String?>(null) } // null = sin error

    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it; mensajeError = null },
            label = { Text("Nombre") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = nickname,
            onValueChange = { nickname = it; mensajeError = null },
            label = { Text("Nickname") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = rol,
            onValueChange = { rol = it; mensajeError = null },
            label = { Text("Rol") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        // Edad y nivel en la misma fila para ahorrar espacio
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = edad,
                onValueChange = { edad = it; mensajeError = null },
                label = { Text("Edad") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), // teclado numérico
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = nivel,
                onValueChange = { nivel = it; mensajeError = null },
                label = { Text("Nivel (0-100)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
        }

        // Mensaje de error solo si la validación ha fallado
        mensajeError?.let { error ->
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        Button(
            onClick = {
                val error = validarJugador(nombre, nickname, rol, edad, nivel)
                if (error != null) {
                    mensajeError = error                      // validar
                } else {
                    onAnadirJugador(
                        nombre.trim(), nickname.trim(), rol.trim(),
                        edad.trim().toInt(),                  // ya validado: seguro que es Int
                        nivel.trim().toInt()
                    )
                    nombre = ""                               // limpiar campos
                    nickname = ""
                    rol = ""
                    edad = ""
                    nivel = ""
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Añadir jugador")
        }
    }
}
