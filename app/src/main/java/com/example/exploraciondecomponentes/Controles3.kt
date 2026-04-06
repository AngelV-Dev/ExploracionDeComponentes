package com.example.exploraciondecomponentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeccionAvanzadosParte1() {
    Column(
        modifier = Modifier.fillMaxSize().padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("3. AVANZADOS (1-6)", fontWeight = FontWeight.Bold, fontSize = 20.sp)

        // 1. BOTTOM NAVIGATION (NavigationBar en M3)
        ItemContenedorTres("1. BottomNavigation", Color(0xFFE8F5E9)) {
            NavigationBar(modifier = Modifier.height(60.dp)) {
                NavigationBarItem(selected = true, onClick = {}, icon = { Icon(Icons.Default.Favorite, null) }, label = { Text("Inicio", fontSize = 10.sp) })
                NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Default.Person, null) }, label = { Text("Perfil", fontSize = 10.sp) })
            }
        }

        // 2. DIALOG (Muestra visual compacta)
        ItemContenedorTres("2. Dialog", Color(0xFFE1F5FE)) {
            Surface(shape = RoundedCornerShape(8.dp), color = Color.White, shadowElevation = 2.dp) {
                Text("Ventana de diálogo personalizada", Modifier.padding(8.dp), fontSize = 12.sp)
            }
        }

        // 3. DIVIDER (HorizontalDivider en M3)
        ItemContenedorTres("3. Divider", Color(0xFFF5F5F5)) {
            Column {
                Text("Arriba", fontSize = 11.sp)
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 2.dp, color = Color.Gray)
                Text("Abajo", fontSize = 11.sp)
            }
        }

        // 4. DROPDOWN MENU (Simulación visual)
        ItemContenedorTres("4. DropDownMenu", Color(0xFFFFF3E0)) {
            Box(Modifier.background(Color.White).padding(8.dp).fillMaxWidth()) {
                Text("Opciones: Item 1 | Item 2 ▼", fontSize = 12.sp)
            }
        }

        // 5. LAZY VERTICAL GRID
        ItemContenedorTres("5. LazyVerticalGrid", Color(0xFFF3E5F5)) {
            Box(Modifier.height(60.dp)) {
                LazyVerticalGrid(columns = GridCells.Fixed(4)) {
                    items(4) { Box(Modifier.padding(2.dp).size(30.dp).background(Color.White)) }
                }
            }
        }

        // 6. NAVIGATION RAIL (Menú lateral para tablets/landscape)
        ItemContenedorTres("6. NavigationRail", Color(0xFFE0F2F1)) {
            NavigationRail(modifier = Modifier.height(100.dp)) {
                NavigationRailItem(selected = true, onClick = {}, icon = { Icon(Icons.Default.Settings, null) })
                NavigationRailItem(selected = false, onClick = {}, icon = { Icon(Icons.Default.Face, null) })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeccionAvanzadosParte2() {
    Column(
        modifier = Modifier.fillMaxSize().padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("3. AVANZADOS (7-11)", fontWeight = FontWeight.Bold, fontSize = 20.sp)

        // 7. OUTLINED TEXT FIELD
        ItemContenedorTres("7. OutlinedTextField", Color(0xFFFBE9E7)) {
            OutlinedTextField(value = "Texto de ejemplo", onValueChange = {}, label = { Text("Escribe aquí") }, modifier = Modifier.fillMaxWidth())
        }

        // 8. PAGER (Simulación de páginas)
        ItemContenedorTres("8. Pager", Color(0xFFE8EAF6)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Box(Modifier.size(10.dp).background(Color.Gray, RoundedCornerShape(50)))
                Spacer(Modifier.width(4.dp))
                Box(Modifier.size(10.dp).background(Color.LightGray, RoundedCornerShape(50)))
                Text(" Página 1 de 2", fontSize = 10.sp)
            }
        }

        // 9. SNACKBAR
        ItemContenedorTres("9. Snackbar", Color(0xFF323232)) {
            Snackbar { Text("Mensaje: Archivo guardado", color = Color.White) }
        }

        // 10. TAB ROW
        ItemContenedorTres("10. TabRow", Color(0xFFFFFDE7)) {
            TabRow(selectedTabIndex = 0) {
                Tab(selected = true, onClick = {}, text = { Text("Tab A") })
                Tab(selected = false, onClick = {}, text = { Text("Tab B") })
            }
        }

        // 11. TOOLTIP (Muestra visual)
        ItemContenedorTres("11. Tooltip", Color(0xFFFAFAFA)) {
            Text("Manten presionado para ayuda ⓘ", fontSize = 12.sp, modifier = Modifier.background(Color.Yellow.copy(alpha = 0.2f)))
        }
    }
}

@Composable
fun ItemContenedorTres(nombre: String, color: Color, content: @Composable () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth().background(color, RoundedCornerShape(10.dp)).padding(10.dp)) {
        Text(text = nombre, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        content()
    }
}

@Preview(showBackground = true, showSystemUi = true, name = "Avanzados 1-6")
@Composable
fun PreviewAvanzados1() { MaterialTheme { SeccionAvanzadosParte1() } }

@Preview(showBackground = true, showSystemUi = true, name = "Avanzados 7-11")
@Composable
fun PreviewAvanzados2() { MaterialTheme { SeccionAvanzadosParte2() } }