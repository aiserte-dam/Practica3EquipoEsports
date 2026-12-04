package com.example.pmdm_practica3_equipoesports.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pmdm_practica3_equipoesports.R
import com.example.pmdm_practica3_equipoesports.data.Jugador
import com.example.pmdm_practica3_equipoesports.data.JugadoresEjemplo
import com.example.pmdm_practica3_equipoesports.ui.theme.PMDMPractica3EquipoEsportsTheme

// ---------- PANTALLA PRINCIPAL ----------
@Composable
fun PantallaEquipo() {
    // Lista observable: al añadir/borrar/editar, la UI se recompone sola
    val jugadores = JugadoresEjemplo.jugadores
    // null = sin diálogo; un jugador = mostrar diálogo para ese jugador
    var jugadorAEliminar by remember { mutableStateOf<Jugador?>(null) }
    var jugadorAEditar by remember { mutableStateOf<Jugador?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEFF2F8))
            .statusBarsPadding()
    ) {
        Text(
            text = "TEAM TITANS",
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 16.dp)
        )

        // CONTADOR: lee jugadores.size -> se recompone solo al añadir o eliminar
        Contador(
            total = jugadores.size,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 8.dp)
        )

        FormularioJugador(
            onAnadirJugador = { nombre, nickname, rol, edad, nivel ->
                // id único: el mayor actual + 1 (nunca size + 1)
                val nuevoId = (jugadores.maxOfOrNull { it.id } ?: 0) + 1
                jugadores.add(Jugador(nuevoId, nombre, nickname, rol, edad, nivel))
            }
        )
        Spacer(modifier = Modifier.height(8.dp))

        // weight(1f): la lista ocupa el espacio restante
        ListaJugadores(
            jugadores = jugadores,
            onEliminar = { jugador -> jugadorAEliminar = jugador },  // abre el diálogo
            onEditar = { jugador -> jugadorAEditar = jugador },
            modifier = Modifier.weight(1f)
        )

        // El diálogo existe solo mientras jugadorAEliminar no sea null
        jugadorAEliminar?.let { jugador ->
            DialogoEliminar(
                jugador = jugador,
                onConfirmar = {
                    jugadores.remove(jugador)   // la lista (y el contador) se actualizan solos
                    jugadorAEliminar = null      // cierra el diálogo
                },
                onCancelar = { jugadorAEliminar = null }
            )
        }

        jugadorAEditar?.let { jugador ->
            DialogoEditar(
                jugador = jugador,
                onGuardar = { jugadorEditado ->
                    val posicion = jugadores.indexOfFirst { it.id == jugadorEditado.id }
                    if (posicion != -1) {
                        jugadores[posicion] = jugadorEditado   // sustituye -> la lista se actualiza
                    }
                    jugadorAEditar = null
                },
                onCancelar = { jugadorAEditar = null }
            )
        }
    }
}

// ---------- CONTADOR ----------
@Composable
fun Contador(total: Int, modifier: Modifier = Modifier) {
    Text(
        text = "Jugadores en plantilla: $total",
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold,
        color = Color(0xFF1B1F3B),
        modifier = modifier
    )
}

// ---------- LISTA (Actividad 3) ----------
@Composable
fun ListaJugadores(
    jugadores: List<Jugador>,
    onEliminar: (Jugador) -> Unit,
    onEditar: (Jugador) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier.fillMaxWidth()) {
        // key = id -> cada fila tiene identidad estable al borrar/editar
        items(jugadores, key = { it.id }) { jugador ->
            JugadorItem(
                jugador = jugador,
                onEliminarClick = { onEliminar(jugador) }, // avisa de QUÉ jugador
                onEditarClick = { onEditar(jugador) }
            )
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 32.dp, vertical = 4.dp),
                thickness = 1.dp,
                color = Color(0xFFB0B8C8)
            )
        }
    }
}

// ---------- FILA DE UN JUGADOR ----------
@Composable
fun JugadorItem(
    jugador: Jugador,
    onEliminarClick: () -> Unit,
    onEditarClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Box: apila la foto (o el avatar) y la chapa con el nivel, como en la práctica 3
        Box {
            FotoJugador(jugador = jugador)
            Text(
                text = "${jugador.nivel}",
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            )
        }

        // weight(1f): los textos ocupan el hueco y empujan los botones a la derecha
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 16.dp)
        ) {
            Text(
                text = jugador.nickname,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B1F3B)
            )
            Text(text = jugador.nombre, fontSize = 15.sp, color = Color.DarkGray)
            Text(text = jugador.rol, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary)
            Text(
                text = "${jugador.edad} años · Nivel: ${jugador.nivel}",
                fontSize = 14.sp,
                color = Color.DarkGray
            )
        }

        // Botones de operaciones
        Column {
            TextButton(onClick = onEditarClick) {
                Text("Editar")
            }
            TextButton(onClick = onEliminarClick) {
                Text("Eliminar", color = MaterialTheme.colorScheme.error)
            }
        }
    }
}

// ---------- FOTO O AVATAR ----------
@Composable
fun FotoJugador(jugador: Jugador, modifier: Modifier = Modifier) {
    val imagen = jugador.imagen   // variable local: así Kotlin permite el smart cast
    if (imagen != null) {
        // Jugador de la plantilla inicial: su foto, circular y recortada
        Image(
            painter = painterResource(id = imagen),
            contentDescription = "Foto de ${jugador.nickname}",
            contentScale = ContentScale.Crop,
            modifier = modifier
                .size(64.dp)
                .clip(CircleShape)
        )
    } else {
        // Jugador nuevo (sin foto): avatar con la inicial
        Box(
            modifier = modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = jugador.nombre.take(1),
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// ---------- DIÁLOGO DE CONFIRMACIÓN (Actividad 4) ----------
@Composable
fun DialogoEliminar(
    jugador: Jugador,
    onConfirmar: () -> Unit,
    onCancelar: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onCancelar,   // tocar fuera o pulsar Atrás = cancelar
        title = { Text("Eliminar jugador") },
        text = { Text("¿Estás seguro de que deseas eliminar a ${jugador.nickname}?") },
        confirmButton = {
            TextButton(onClick = onConfirmar) {
                Text("Eliminar", color = MaterialTheme.colorScheme.error)
            }
        },
        dismissButton = {
            TextButton(onClick = onCancelar) {
                Text("Cancelar")
            }
        }
    )
}

// ---------- DIÁLOGO DE EDICIÓN (Actividad 5) ----------
@Composable
fun DialogoEditar(
    jugador: Jugador,
    onGuardar: (Jugador) -> Unit,
    onCancelar: () -> Unit
) {
    // Los campos empiezan con los datos actuales del jugador
    var nombre by remember { mutableStateOf(jugador.nombre) }
    var nickname by remember { mutableStateOf(jugador.nickname) }
    var rol by remember { mutableStateOf(jugador.rol) }
    var edad by remember { mutableStateOf(jugador.edad.toString()) }    // Int -> String para el TextField
    var nivel by remember { mutableStateOf(jugador.nivel.toString()) }
    var mensajeError by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text("Editar jugador") },
        text = {
            Column {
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
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = edad,
                        onValueChange = { edad = it; mensajeError = null },
                        label = { Text("Edad") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = nivel,
                        onValueChange = { nivel = it; mensajeError = null },
                        label = { Text("Nivel") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                }
                mensajeError?.let { error ->
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val error = validarJugador(nombre, nickname, rol, edad, nivel)
                if (error != null) {
                    mensajeError = error
                } else {
                    // copy() mantiene el id original Y la foto, y cambia el resto
                    onGuardar(
                        jugador.copy(
                            nombre = nombre.trim(),
                            nickname = nickname.trim(),
                            rol = rol.trim(),
                            edad = edad.trim().toInt(),
                            nivel = nivel.trim().toInt()
                        )
                    )
                }
            }) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onCancelar) { Text("Cancelar") }
        }
    )
}

// ---------- PREVIEWS ----------
@Preview(showBackground = true)
@Composable
fun JugadorItemPreview() {
    PMDMPractica3EquipoEsportsTheme {
        JugadorItem(
            jugador = Jugador(1, "Alexia Putellas", "La Reina", "Centrocampista", 21, 87, R.drawable.foto1),
            onEliminarClick = {},
            onEditarClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun JugadorNuevoPreview() {
    PMDMPractica3EquipoEsportsTheme {
        JugadorItem(
            jugador = Jugador(6, "Laia Aleixandri", "Laia", "Defensa", 24, 80),  // sin foto -> avatar
            onEliminarClick = {},
            onEditarClick = {}
        )
    }
}
