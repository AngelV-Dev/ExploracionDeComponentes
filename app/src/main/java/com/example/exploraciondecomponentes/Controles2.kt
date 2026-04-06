package com.example.exploraciondecomponentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeccionControlesFinalLimpia() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("2. CONTROLES (6-12)", fontWeight = FontWeight.Bold, fontSize = 20.sp)

        // 6. IMAGE
        ItemContenedorDos("6. Image", Color(0xFFE0F2F1)) {
            Image(
                painter = painterResource(id = R.drawable.android_logo),
                contentDescription = null,
                modifier = Modifier.size(50.dp)
            )
        }

        // 7. PROGRESS BAR
        ItemContenedorDos("7. ProgressBar", Color(0xFFE8EAF6)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                LinearProgressIndicator(modifier = Modifier.weight(1f))
                CircularProgressIndicator(modifier = Modifier.size(25.dp))
            }
        }

        // 8. RADIO BUTTON
        ItemContenedorDos("8. Radio Button", Color(0xFFFFFDE7)) {
            RadioButton(selected = true, onClick = {})
        }

        // 9. SLIDER
        ItemContenedorDos("9. Slider", Color(0xFFF1F8E9)) {
            Slider(value = 0.6f, onValueChange = {})
        }

        // 10. SPACER
        ItemContenedorDos("10. Spacer", Color(0xFFFAFAFA)) {
            Text("Espacio abajo...")
            Spacer(modifier = Modifier.height(15.dp))
            Text("...Espacio arriba")
        }

        // 11. SWITCH
        ItemContenedorDos("11. Switch", Color(0xFFFBE9E7)) {
            Switch(checked = true, onCheckedChange = {})
        }

        // 12. TOPAPPBAR (Versión corregida para M3)
        ItemContenedorDos("12. TopAppBar", Color(0xFFECEFF1)) {
            TopAppBar(
                title = { Text("App Bar", fontSize = 16.sp) },
                navigationIcon = { Icon(Icons.Default.ArrowBack, null) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.LightGray
                )
            )
        }
    }
}
@Composable
fun ItemContenedorDos(nombre: String, color: Color, content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color, RoundedCornerShape(10.dp))
            .padding(10.dp)
    ) {
        Text(text = nombre, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        content()
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewControlesFinalLimpia() {
    MaterialTheme {
        SeccionControlesFinalLimpia()
    }
}