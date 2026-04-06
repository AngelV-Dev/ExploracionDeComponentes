package com.example.exploraciondecomponentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeccionControlesParte1() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("2. CONTROLES (Parte 1)", fontWeight = FontWeight.Bold, fontSize = 20.sp)

        // 1. ALERT DIALOG (Muestra visual)
        ItemContenedor1("1. AlertDialog", Color(0xFFE1F5FE)) {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
                Column(Modifier.padding(8.dp)) {
                    Text("¿Confirmar acción?", fontWeight = FontWeight.Bold)
                    Text("Este es un diálogo simulado.", fontSize = 12.sp)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                        TextButton(onClick = {}) { Text("OK") }
                    }
                }
            }
        }

        // 2. CARD
        ItemContenedor1("2. Card", Color(0xFFF3E5F5)) {
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(8.dp)) {
                Text("Contenedor Card básico.", Modifier.padding(16.dp))
            }
        }

        // 3. CHECKBOX
        ItemContenedor1("3. Checkbox", Color(0xFFE8F5E9)) {
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Checkbox(checked = true, onCheckedChange = {})
                Text("Opción seleccionada")
            }
        }

        // 4. FLOATING ACTION BUTTON (FAB)
        ItemContenedor1("4. FloatingActionButton", Color(0xFFFFF3E0)) {
            FloatingActionButton(onClick = {}, containerColor = Color(0xFFBBDEFB)) {
                Icon(androidx.compose.material.icons.Icons.Default.Add, contentDescription = null)
            }
        }

        // 5. ICON
        ItemContenedor1("5. Icon", Color(0xFFFCE4EC)) {
            Icon(androidx.compose.material.icons.Icons.Default.Favorite, "Fav", tint = Color.Red, modifier = Modifier.size(30.dp))
        }

    }
}

@Composable
fun ItemContenedor1(nombre: String, color: Color, content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color, RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Text(
            text = nombre,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 18.sp,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(8.dp))
        content()
    }
}

@Preview(showBackground = true, showSystemUi = true, name = "Controles 1-6")
@Composable
fun PreviewControles1() {
    MaterialTheme { SeccionControlesParte1() }
}