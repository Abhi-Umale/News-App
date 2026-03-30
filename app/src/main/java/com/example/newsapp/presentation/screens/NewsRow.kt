package com.example.newsapp.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.newsapp.domain.model.Article

@Composable
fun NewsRow(article: Article, onClick: () -> Unit, modifier: Modifier = Modifier) {

    Row(modifier = modifier
        .fillMaxWidth()
        .padding(6.dp)
        .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        //Image
        Column(modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AsyncImage(
                model = article.urlToImage,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.height(120.dp)
                    .clip(RoundedCornerShape(16.dp)),
            )
        }
        Spacer(modifier = Modifier.width(5.dp))
        //Content
        Column(modifier = Modifier.weight(1.85f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = article.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.surface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(8.dp)
            )
            Row (verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()){
                Icon(imageVector = Icons.Default.Create,
                    contentDescription = "Writer Name",
                    tint = MaterialTheme.colorScheme.onPrimary.copy(0.8f),
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.padding(3.dp))
                Text("News", // Source name logic could be here
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
            Row(modifier = Modifier.fillMaxWidth().padding(top = 6.dp,end = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row (verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)){
                    Icon(imageVector = Icons.Default.Create,
                        contentDescription = "Writer Name",
                        tint = MaterialTheme.colorScheme.tertiary.copy(0.4f),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.padding(3.dp))
                    Text(article.author,
                        modifier = Modifier.weight(0.5f),
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.tertiary.copy(0.5f)
                    )
                }
                Text("Trending",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground.copy(0.5f)
                )
            }
        }
    }
}