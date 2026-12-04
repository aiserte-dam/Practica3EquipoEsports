package com.example.pmdm_practica3_equipoesports

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.pmdm_practica3_equipoesports.ui.PantallaEquipo
import com.example.pmdm_practica3_equipoesports.ui.theme.PMDMPractica3EquipoEsportsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()   // la app se dibuja detrás de la barra de estado
        setContent {
            PMDMPractica3EquipoEsportsTheme {
                PantallaEquipo()
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaEquipoPreview() {
    PMDMPractica3EquipoEsportsTheme {
        PantallaEquipo()
    }
}
