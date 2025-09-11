package com.example.practico1.ui.ui.Activities

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practico1.Models.PostComida
import com.example.practico1.ui.ui.theme.Practico1Theme

class LikesActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        @Suppress("UNCHECKED_CAST")
        val comidasConLike = intent.getSerializableExtra("comidas_likes") as? ArrayList<PostComida> ?: arrayListOf()

        setContent {
            Practico1Theme {
                Scaffold(
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = { Text("LIKES") },
                            navigationIcon = {
                                IconButton(onClick = { finish() }) {
                                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                                }
                            }
                        )
                    }
                ) { innerPadding ->
                    PantallaLikes(
                        comidasConLike = comidasConLike,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaLikes(comidasConLike: List<PostComida>, modifier: Modifier = Modifier) {
    if (comidasConLike.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Aún no has dado like a ninguna comida")
        }
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(comidasConLike) { comida ->
                ComidaFavoritaItem(comida)
            }
        }
    }
}
@Composable
fun ComidaFavoritaItem(comida: PostComida) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(RoundedCornerShape(12.dp))
        ) {
            ComidaImagen(
                url = comida.imagenComida,
                nombreComida = comida.nombreComida,
                modifier = Modifier.fillMaxSize()
            )
        }


        Column(
            modifier = Modifier
                .padding(start = 16.dp)
                .weight(1f)
        ) {
            Text(
                text = comida.nombreComida,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
        }

        Icon(
            imageVector = Icons.Default.Favorite,
            contentDescription = null,
            tint = Red,
            modifier = Modifier
                .padding(8.dp)
                .size(24.dp)
        )
    }
}



@Preview(showBackground = true)
@Composable
fun ComidaFavoritaItemPreview() {
    Practico1Theme {
        ComidaFavoritaItem(
            comida = PostComida(
                "Hamburguesa",
                "https://images.pexels.com/photos/70497/pexels-photo-70497.jpeg"
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaLikesConDatosPreview() {
    Practico1Theme {
        PantallaLikes(
            comidasConLike = listOf(
                PostComida(
                    "Pizza",
                    "https://cdn.bolivia.com/gastronomia/2011/08/25/pizza-margarita-3684.webp"
                ),
                PostComida(
                    "Tacos",
                    "https://images.pexels.com/photos/2336674/pexels-photo-2336674.jpeg"
                )
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaLikesVaciaPreview() {
    Practico1Theme {
        PantallaLikes(comidasConLike = emptyList())
    }
}