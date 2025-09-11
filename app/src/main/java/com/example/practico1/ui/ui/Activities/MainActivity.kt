
package com.example.practico1.ui.ui.Activities
import com.example.practico1.ui.theme.Practico1Theme

import com.example.practico1.Listas.Comidarepository
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.practico1.ui.theme.Practico1Theme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack

import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.text.font.FontWeight
import coil.request.CachePolicy
import coil.request.ImageRequest
import coil.size.Scale
import com.example.practico1.Models.PostComida
import com.example.practico1.R
import com.example.practico1.ui.ui.Activities.ComidaFavoritaItem
import com.example.practico1.ui.ui.Activities.LikesActivity
import com.example.practico1.ui.ui.Activities.PantallaLikes


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practico1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TinderFood(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun FavoritosButton(
    foodConLikes: List<PostComida>,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    FloatingActionButton(
        onClick = {
            val intent = Intent(context, LikesActivity::class.java).apply {
                putExtra("comidas_likes", ArrayList(foodConLikes))
            }
            context.startActivity(intent)
        },
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = Color.White
    ) {
        Icon(
            imageVector = Icons.Default.Favorite,
            contentDescription = "Ver mis LIKES"
        )
    }
}


@Composable
fun TinderFood(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val comidas = remember {
        Comidarepository.getTiposComida().associateWith { tipo ->
            Comidarepository.getImagenes(tipo)
        }
    }


    val foodConLikes = remember { mutableStateListOf<PostComida>() }


    var tiposComida by remember { mutableStateOf(comidas.keys.toList()) }
    var tipoComidaActual by remember { mutableIntStateOf(0) }
    var indiceImagenActual by remember { mutableIntStateOf(0) }

    val avanzarCategoria = {
        tiposComida = tiposComida.toMutableList().apply {
            if (tipoComidaActual in indices) removeAt(tipoComidaActual)
        }
        if (tipoComidaActual >= tiposComida.size) {
            tipoComidaActual = maxOf(0, tiposComida.size - 1)
        }
        indiceImagenActual = 0
    }

    if (tiposComida.isEmpty()) {
        Box(modifier = modifier.fillMaxSize().padding(16.dp)) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = null,
                    modifier = Modifier.size(80.dp),
                    tint = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "¡No quedan más comidas!",
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Has revisado todas las opciones disponibles",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(32.dp))


                Button(
                    onClick = {
                        tiposComida = comidas.keys.toList()
                        tipoComidaActual = 0
                        indiceImagenActual = 0
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Reiniciar exploración")
                }

                Spacer(modifier = Modifier.height(16.dp))


                OutlinedButton(
                    onClick = {
                        val intent = Intent(context, LikesActivity::class.java).apply {
                            putExtra("comidas_likes", ArrayList(foodConLikes))
                        }
                        context.startActivity(intent)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Ver mis favoritos (${foodConLikes.size})")
                }
            }


            FavoritosButton(
                foodConLikes = foodConLikes,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .size(56.dp)
            )
        }
        return
    }


    val nombreComidaActual = tiposComida[tipoComidaActual]
    val imagenesComidaActual = comidas[nombreComidaActual] ?: emptyList()
    val comidaActual = imagenesComidaActual[indiceImagenActual]

    Box(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ComidaCard(
                comida = comidaActual,
                totalImagenes = imagenesComidaActual.size,
                indiceActual = indiceImagenActual,
                onAnterior = { if (indiceImagenActual > 0) indiceImagenActual-- },
                onSiguiente = { if (indiceImagenActual < imagenesComidaActual.size - 1) indiceImagenActual++ },
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.height(16.dp))

            ComidaControles(
                onNoMeGusta = {
                    avanzarCategoria()
                },
                onMeGusta = {
                    foodConLikes.add(comidaActual)
                    avanzarCategoria()
                }
            )
        }
        FavoritosButton(
            foodConLikes = foodConLikes,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp)
                .size(56.dp)
        )
    }
}

@Composable
fun ComidaCard(
    comida: PostComida,
    totalImagenes: Int,
    indiceActual: Int,
    modifier: Modifier = Modifier,
    onAnterior: () -> Unit,
    onSiguiente: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(0.7f),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            ComidaImagen(
                url = comida.imagenComida,
                nombreComida = comida.nombreComida,
                modifier = Modifier.fillMaxSize()
            )


            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.7f)
                            ),
                            startY = 300f
                    )
                    )
            )


            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            ) {
                Text(
                    text = comida.nombreComida,
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .align(Alignment.TopCenter),
                horizontalArrangement = Arrangement.Center
            ) {
                for (i in 0 until totalImagenes) {
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .size(8.dp)
                            .background(
                                color = if (i == indiceActual) Color.White else Color.White.copy(
                                    alpha = 0.5f
                                ),
                                shape = CircleShape
                            )
                    )
                }
            }

            Row(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable(enabled = indiceActual > 0) { onAnterior() }
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable(enabled = indiceActual < totalImagenes - 1) { onSiguiente() }
                )
            }
        }
    }
}

@Composable
fun ComidaImagen(
    url: String,
    nombreComida: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    // Verificar si es un recurso local (formato: drawable://nombre_imagen)
    if (url.startsWith("drawable://")) {
        val resourceName = url.removePrefix("drawable://")
        val resourceId = context.resources.getIdentifier(
            resourceName.substringBefore("."), // Remover extensión si existe
            "drawable",
            context.packageName
        )

        if (resourceId != 0) {
            Image(
                painter = painterResource(id = resourceId),
                contentDescription = "Imagen de $nombreComida",
                contentScale = ContentScale.Crop,
                modifier = modifier
            )
        } else {
            // Fallback si no encuentra la imagen local
            Image(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = "Imagen de $nombreComida",
                contentScale = ContentScale.Crop,
                modifier = modifier
            )
        }
    } else {

        AsyncImage(
            model = ImageRequest.Builder(context)
                .data(url)
                .crossfade(300)
                .size(800, 1200)
                .scale(Scale.FILL)
                .memoryCachePolicy(CachePolicy.ENABLED)
                .diskCachePolicy(CachePolicy.ENABLED)
                .networkCachePolicy(CachePolicy.ENABLED)
                .build(),
            contentDescription = "Imagen de $nombreComida",
            placeholder = painterResource(R.drawable.ic_launcher_foreground),
            error = painterResource(R.drawable.ic_launcher_foreground),
            contentScale = ContentScale.Crop,
            modifier = modifier
        )
    }
}

@Composable
fun ComidaControles(
    onNoMeGusta: () -> Unit,
    onMeGusta: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier
                .size(80.dp)
                .clickable(onClick = onNoMeGusta),
            shape = CircleShape,
            color = Color.White,
            shadowElevation = 10.dp,
            border = BorderStroke(2.dp, Red.copy(alpha = 0.5f))
        ) {
            Box(
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "No me gusta",
                    tint = Red,
                    modifier = Modifier.size(40.dp)
                )
            }
        }

        Surface(
            modifier = Modifier
                .size(80.dp)
                .clickable(onClick = onMeGusta),
            shape = CircleShape,
            color = Color.White,
            shadowElevation = 10.dp,
            border = BorderStroke(2.dp, Color(0xFF00E676).copy(alpha = 0.5f))
        ) {
            Box(
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Me gusta",
                    tint = Color(0xFF00E676),
                    modifier = Modifier.size(40.dp)
                )
            }
        }
    }
}







@Preview(showBackground = true)
@Composable
fun TinderComidaPreview() {
    Practico1Theme {
        TinderFood()
    }
}



@Preview(showBackground = true)
@Composable
fun ComidaCardPreview() {
    Practico1Theme {
        ComidaCard(
            comida = PostComida(
                "Pizza",
                "https://cdn.bolivia.com/gastronomia/2011/08/25/pizza-margarita-3684.webp"
            ),
            totalImagenes = 4,
            indiceActual = 1,
            onAnterior = {},
            onSiguiente = {}
        )
    }
}


/*@Preview(showBackground = true)
@Composable
fun ComidaControlesPreview() {
    Practico1Theme {
        ComidaControles(
            onNoMeGusta = {},
            onMeGusta = {}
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
                "https://www.cocinayvino.com/wp-content/uploads/2020/01/hamburguesa-casera.jpg"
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
                    "Hamburguesa",
                    "https://www.cocinayvino.com/wp-content/uploads/2020/01/hamburguesa-casera.jpg"
                ),
                PostComida(
                    "Tacos",
                    "https://www.cocinayvino.com/wp-content/uploads/2020/03/tacos-mexicanos.jpg"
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

 */