package com.example.exploraciondecomponentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SeccionContenedores() {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("1. CONTENEDORES", fontWeight = FontWeight.Bold) })
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // 1. LAZY COLUMN
            item {
                ItemContenedor("1. LazyColumn", Color(0xFFE3F2FD)) {
                    Text("Contenedor principal con scroll vertical.")
                }
            }

            // 2. LAZY ROW
            item {
                ItemContenedor("2. LazyRow", Color(0xFFFCE4EC)) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(5) { i ->
                            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                                Text("Item $i", modifier = Modifier.padding(16.dp))
                            }
                        }
                    }
                }
            }

            // 3. GRID (LazyVerticalGrid limitado en altura)
            item {
                ItemContenedor("3. Grid", Color(0xFFE8F5E9)) {
                    Box(Modifier.height(80.dp)) {
                        LazyVerticalGrid(columns = GridCells.Fixed(3)) {
                            items(6) { Text("C-$it", Modifier.padding(4.dp)) }
                        }
                    }
                }
            }

            // 4. CONSTRAINT LAYOUT (Nota: Requiere implementación visual)
            item {
                ItemContenedor("4. ConstraintLayout", Color(0xFFFFF3E0)) {
                    Text("Organización basada en restricciones relativas.")
                }
            }

            // 5. SCAFFOLD (Es el contenedor que tiene el TopAppBar arriba)
            item {
                ItemContenedor("5. Scaffold", Color(0xFFF3E5F5)) {
                    Text("Estructura base con TopBar y BottomBar.")
                }
            }

            // 6. SURFACE
            item {
                ItemContenedor("6. Surface", Color(0xFFE0F7FA)) {
                    Surface(shadowElevation = 4.dp, shape = RoundedCornerShape(8.dp), color = Color.White) {
                        Text("Superficie con elevación", Modifier.padding(8.dp))
                    }
                }
            }

            // 7. CHIP
            item {
                ItemContenedor("7. Chip", Color(0xFFFFFDE7)) {
                    SuggestionChip(onClick = {}, label = { Text("Componente Chip") })
                }
            }

            // 8. BACKDROP SCAFFOLD
            item {
                ItemContenedor("8. BackdropScaffold", Color(0xFFF5F5F5)) {
                    Text("Contenedor de dos capas (fondo y frente).")
                }
            }

            // 9. FLOWROW (Corregido: Sin parámetros experimentales de spacing)
            item {
                ItemContenedor("9. FlowRow", Color(0xFFE8EAF6)) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        repeat(4) {
                            Text("Tag $it", Modifier.background(Color.White).padding(4.dp))
                        }
                    }
                }
            }

            // 10. FLOWCOLUMN
            item {
                ItemContenedor("10. FlowColumn", Color(0xFFEFEBE9)) {
                    Text("Salto de línea automático en columnas.")
                }
            }
        }
    }
}

@Composable
fun ItemContenedor(nombre: String, color: Color, content: @Composable () -> Unit) {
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
@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "Vista de Contenedores"
)
@Composable
fun PreviewSeccionContenedores() {
    MaterialTheme {
        SeccionContenedores()
    }
}