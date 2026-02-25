package com.example.artspace

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.AddBox
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class BeksinskiArt(
    val id: Int,
    val title: String,
    val year: String,
    val description: String
)

@Composable
fun BeksinskiGalleryScreen() {
    var selectedPost by remember { mutableStateOf<BeksinskiArt?>(null) }
    val officialUsername = "beksinski_archive"

    if (selectedPost == null) {
        MainGridScreen(username = officialUsername, onPostClick = { selectedPost = it })
    } else {
        PostDetailScreen(username = officialUsername, post = selectedPost!!, onBack = { selectedPost = null })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainGridScreen(username: String, onPostClick: (BeksinskiArt) -> Unit) {
    val context = LocalContext.current

    // Diccionario de datos para las 24 fotos
    val artInfoMap = mapOf(
        1 to Triple("Catedral de Huesos", "1972", "Una de las obras más icónicas de su periodo de realismo fantástico."),
        2 to Triple("Los Guardianes", "1984", "Representación del aislamiento y la estructura orgánica."),
        3 to Triple("El Ritual", "1978", "Exploración de colores ocres y formas antropomórficas."),
        4 to Triple("Valle de Sombras", "1981", "Paisaje distópico con estructuras monumentales."),
        5 to Triple("Grito Cósmico", "1970", "El inicio de su etapa más oscura y surrealista."),
        6 to Triple("Centinela del Tiempo", "1985", "Fusión entre arquitectura y anatomía humana.")
        // El código generará títulos genéricos para el resto del 7 al 24
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(username, fontWeight = FontWeight.Bold) },
                actions = {
                    Icon(Icons.Outlined.AddBox, null, Modifier.padding(horizontal = 8.dp))
                    Icon(Icons.Default.Menu, null, Modifier.padding(horizontal = 8.dp))
                }
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.padding(padding).fillMaxSize()
        ) {
            item(span = { GridItemSpan(3) }) { ProfileHeaderSection(username) }

            items(24) { index ->
                val imgNum = index + 1
                val resId = context.resources.getIdentifier("beksinski_$imgNum", "drawable", context.packageName)
                val info = artInfoMap[imgNum] ?: Triple("Obra Fantástica #$imgNum", "1975-1990", "Parte de la colección privada de realismo fantástico.")

                if (resId != 0) {
                    Image(
                        painter = painterResource(id = resId),
                        contentDescription = null,
                        modifier = Modifier
                            .aspectRatio(1f)
                            .padding(1.dp)
                            .clickable {
                                onPostClick(BeksinskiArt(resId, info.first, info.second, info.third))
                            },
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostDetailScreen(username: String, post: BeksinskiArt, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Publicaciones", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState())) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = R.drawable.perfil),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp).clip(CircleShape),
                    contentScale = ContentScale.Crop // Corregido el parámetro
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(username, fontWeight = FontWeight.Bold)
            }

            Image(
                painter = painterResource(id = post.id),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().aspectRatio(1f),
                contentScale = ContentScale.Crop
            )

            Row(modifier = Modifier.padding(8.dp)) {
                Icon(Icons.Default.FavoriteBorder, null, Modifier.padding(8.dp))
                Icon(Icons.Outlined.ChatBubbleOutline, null, Modifier.padding(8.dp))
                Icon(Icons.AutoMirrored.Filled.Send, null, Modifier.padding(8.dp))
            }

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(buildAnnotatedString {
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("$username ") }
                    append("Analizando '${post.title}'. ${post.description}")
                }, fontSize = 14.sp)

                Text(
                    text = "Año de creación: ${post.year}",
                    color = Color.Gray,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun ProfileHeaderSection(username: String) {
    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.perfil),
                contentDescription = null,
                modifier = Modifier.size(80.dp).clip(CircleShape).border(1.dp, Color.Gray, CircleShape),
                contentScale = ContentScale.Crop
            )
            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.SpaceEvenly) {
                StatItem("24", "Publicaciones")
                StatItem("1929", "Nace")
                StatItem("2005", "Muere")
            }
        }
        Text("Zdzisław Beksiński", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp))
        Text("Dystopian Surrealism • Poland", color = Color.Gray, fontSize = 14.sp)
    }
}

@Composable
fun StatItem(number: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(number, fontWeight = FontWeight.Bold, fontSize = 18.sp); Text(label, fontSize = 12.sp)
    }
}