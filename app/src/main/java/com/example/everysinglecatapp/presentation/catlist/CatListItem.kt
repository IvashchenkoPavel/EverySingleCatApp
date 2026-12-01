package com.example.everysinglecatapp.presentation.catlist

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.everysinglecatapp.R
import com.example.everysinglecatapp.domain.model.Cat

@Composable
fun CatItem(
    cat: Cat,
    modifier: Modifier = Modifier,
    onSelectedCatId: (String?) -> Unit
) {
    Card(
        modifier = modifier.padding(horizontal = 5.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Max)
                .padding(16.dp)
                .clickable(onClick = {
                    if (cat.idApi.isNotBlank()){
                        onSelectedCatId(cat.idApi)
                    }
                })
        ) {
            AsyncImage(
                cat.imageUrl,
                contentDescription = cat.name,
                placeholder = painterResource(R.drawable.search_off),
                error = painterResource(R.drawable.search_off),
                fallback = painterResource(R.drawable.search_off),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .weight(2f)
                    .size(120.dp)
                    .align(Alignment.CenterVertically)
                    .clip(RoundedCornerShape(10.dp))
                    .border(width = 2.dp, color = Color.Gray, shape = RoundedCornerShape(10.dp))
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(
                modifier = Modifier
                    .weight(3f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = cat.name,
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.DarkGray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Life span: ${cat.lifeSpan ?: ""}",
                    fontStyle = FontStyle.Italic,
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = cat.description ?: "no description",
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = cat.origin ?: "no origin",
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.DarkGray
                )
            }
        }
    }
}

