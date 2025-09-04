package com.cesarcarrillo.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cesarcarrillo.newsapp.ui.theme.NewsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { _ ->
                    NewsScreen()
                }
            }
        }
    }
}

data class NewsItem(val title: String, val date: String = "febrero 08 • 2024")

private val topHeadlines = listOf(
    NewsItem("El presidente de EE.UU. no muestra signos de arrepentimiento..."),
    NewsItem("Bañarse en la piscina del desierto de Cleopatra"),
    NewsItem("Gigantes tecnológicos")
)

private val worldHeadlines = listOf(
    NewsItem("El rover de Marte envía nuevas imágenes"),
    NewsItem("Crecen las tensiones en la región del Pacífico"),
    NewsItem("Descubren fósil en el norte de África"),
    NewsItem("Mercados globales cierran con pérdidas")
)

@Composable
fun NewsScreen() {
    val accentPurple = Color(0xFF6C4DFF)
    val textPrimary = Color(0xFF111111)
    val textSecondary = Color(0xFF9AA0A6)
    val chipBackground = Color(0xFFECECEC)
    val placeholderColor = Color(0xFFD9D9D9)

    var searchQuery by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Buscar", color = textSecondary) },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Buscar", tint = textSecondary) },
            singleLine = true,
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .border(1.dp, Color(0xFFB8B8B8), RoundedCornerShape(28.dp))
        )

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Noticias", color = textPrimary, fontWeight = FontWeight.Black)
            Spacer(Modifier.width(24.dp))
            Text("Eventos", color = textSecondary)
            Spacer(Modifier.width(24.dp))
            Text("Clima", color = textSecondary)
        }

        Box(
            modifier = Modifier
                .padding(top = 6.dp)
                .width(64.dp)
                .height(3.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(accentPurple)
        )

        Spacer(Modifier.height(12.dp))
        Text("Últimas noticias", color = textPrimary, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
        Spacer(Modifier.height(8.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(topHeadlines) { item ->
                Column(
                    modifier = Modifier
                        .width(250.dp)
                        .height(150.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(accentPurple)
                        .padding(16.dp)
                ) {
                    Text(
                        item.title,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        color = Color.White,
                        fontWeight = FontWeight.Black,
                        fontSize = 16.sp
                    )
                    Spacer(Modifier.weight(1f))
                    Text(item.date, color = Color.White.copy(alpha = 0.9f), fontSize = 12.sp)
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        Text("Alrededor del mundo", color = textPrimary, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
        Spacer(Modifier.height(8.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(worldHeadlines) { item ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.White)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(112.dp)
                            .background(placeholderColor)
                    )
                    Box(
                        modifier = Modifier
                            .padding(10.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(chipBackground)
                            .padding(10.dp)
                    ) {
                        Text(
                            item.title,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            color = textPrimary,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NewsScreenPreview() {
    NewsAppTheme {
        NewsScreen()
    }
}
