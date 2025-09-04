package com.example.newsapp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.newsapp1.ui.theme.NewsApp1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsApp1Theme {
                NewsScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    OutlinedTextField(
                        value = "",
                        onValueChange = {},
                        placeholder = { Text("Buscar") },
                        leadingIcon = {
                            Icon(Icons.Default.Home, contentDescription = "Buscar")
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(40)
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(8.dp)
        ) {

            var selectedTabIndex by remember { mutableIntStateOf(0) }
            val tabs = listOf("Noticias", "Eventos", "Clima")

            TabRow(
                selectedTabIndex = selectedTabIndex,
                modifier = Modifier.fillMaxWidth()
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        enabled = index == 0,
                        text = { Text(title) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Últimas noticias")

            val noticias = listOf(
                "Claudia Sheinbaum bombardeará Pal...",
                "El presidente de EE.UU. no muestra signos de arrepentimiento...",
                "Gigantes tecnológicos marcan el futuro"
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                items(noticias.size) { index ->
                    Box(
                        modifier = Modifier
                            .size(200.dp, 120.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFF7B61FF)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            noticias[index],
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Alrededor del mundo")

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                item {
                    NewsCard(R.drawable.penanieto, "Peñanieto quiere volver al poder, derrocara a sheinbaum")
                }
                item {
                    NewsCard(R.drawable.jefazo, "El jefe de grupo ya no será más Luis Fernando")
                }
                item {
                    NewsCard(R.drawable.gabino, "Mi gato se curó de su enfermedad y esta más sano que nunca")
                }
                item {
                    NewsCard(R.drawable.silueta, "La silueta extraña que sigue apareciendo en La salle")
                }
                item {
                    NewsCard(R.drawable.gala, "La perra más bizca del mundo vive en mi casa")
                }
                item {
                    NewsCard(R.drawable.yo, "Ya me voy a dormir adiós")
                }
            }
        }
    }
}

@Composable
fun NewsCard(imageRes: Int, text: String) {
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.BottomCenter
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = text,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Black.copy(alpha = 0.6f))
                .padding(4.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(text, color = Color.White, textAlign = TextAlign.Center)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NewsScreenPreview() {
    NewsApp1Theme {
        NewsScreen()
    }
}
