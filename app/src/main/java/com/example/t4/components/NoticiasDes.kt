package com.example.t4.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.t4.models.Noticias

@Composable
fun NoticiasDes(news: Noticias) {
    val colors = MaterialTheme.colorScheme

    Box(
        modifier = Modifier
            .width(250.dp)
            .height(200.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(colors.primary)
    ) {
        AsyncImage(
            model = news.imageUrl,
            contentDescription = news.title,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = news.title,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White
            )
            Text(
                text = news.date,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White
            )
        }
    }
}