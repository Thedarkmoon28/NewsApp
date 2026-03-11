package com.example.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.newsapp.ui.theme.NewsAppTheme

data class NewsItem(
    val title: String,
    val date: String = "febrero 08 - 2024",
    val imageUrl: String? = null,
    val color: Color = Color(0xFF6200EE)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NewsScreen()
                }
            }
        }
    }
}

@Composable
fun NewsScreen() {
    val latestNews = listOf(
        NewsItem(
            title = "El presidente de EE.UU. no muestra signos de arrepentimiento...", 
            date = "febrero 08 - 2024",
            imageUrl = "https://picsum.photos/id/10/800/600"
        ),
        NewsItem(
            title = "Bañarse en la piscina de Cleopatra", 
            date = "febrero 08 - 2024",
            imageUrl = "https://picsum.photos/id/20/800/600"
        )
    )

    val worldNews = listOf(
        NewsItem(
            title = "El presidente de EE.UU. no muestra signos de arrepentimiento...",
            imageUrl = "https://picsum.photos/id/30/400/400"
        ),
        NewsItem(
            title = "Bañarse en la piscina del desierto de Cleopatra",
            imageUrl = "https://picsum.photos/id/40/400/400"
        ),
        NewsItem(
            title = "Gigantes tecnológicos",
            imageUrl = "https://picsum.photos/id/50/400/400"
        ),
        NewsItem(
            title = "El rover de Marte envía",
            imageUrl = "https://picsum.photos/id/60/400/400"
        )
    )

    Column(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
        SearchBar()
        
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header Section: Tabs and "Ultimas noticias"
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column {
                    TabsRow()
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Text(
                        text = "Ultimas noticias",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(latestNews) { news ->
                            LatestNewsCard(news)
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(32.dp))
                    
                    Text(
                        text = "Alrededor del mundo",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
            
            // Grid items
            items(worldNews) { news ->
                NewsCard(news = news)
            }
        }
    }
}

@Composable
fun SearchBar() {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        placeholder = { Text("Buscar", color = Color.Gray) },
        leadingIcon = {
            Icon(
                imageVector = Icons.Outlined.Home,
                contentDescription = "Search Icon",
                tint = Color(0xFF3F51B5)
            )
        },
        shape = RoundedCornerShape(30.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = Color(0xFF3F51B5),
            focusedBorderColor = Color(0xFF3F51B5),
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White
        ),
        singleLine = true
    )
}

@Composable
fun TabsRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Noticias",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .width(45.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(Color(0xFF7B61FF))
            )
        }
        Text(
            text = "Eventos",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.LightGray
        )
        Text(
            text = "Clima",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.LightGray
        )
    }
}

@Composable
fun LatestNewsCard(news: NewsItem) {
    Box(
        modifier = Modifier
            .width(280.dp)
            .height(220.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(news.color)
    ) {
        AsyncImage(
            model = news.imageUrl,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.6f // Darken a bit to make text readable
        )
        
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(20.dp)
        ) {
            Text(
                text = news.title,
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 28.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = news.date,
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun NewsCard(news: NewsItem) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Color.LightGray)
    ) {
        AsyncImage(
            model = news.imageUrl,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        
        // Overlay label at the bottom
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(8.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFFD3D3D3).copy(alpha = 0.9f))
                .padding(12.dp)
        ) {
            Text(
                text = news.title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                maxLines = 3,
                lineHeight = 16.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NewsScreenPreview() {
    NewsAppTheme {
        NewsScreen()
    }
}
