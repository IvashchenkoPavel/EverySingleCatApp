package com.example.everysinglecatapp.presentation.catdetails

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.Height
import androidx.compose.material.icons.outlined.Scale
import androidx.compose.material.icons.rounded.HourglassBottom
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.everysinglecatapp.R
import com.example.everysinglecatapp.domain.model.CatDetailsState
import com.example.everysinglecatapp.domain.model.Highlight

@Composable
fun CatDetailScreen(
    catId: String,
    catDetailsViewModel: CatDetailsViewModel,
    onBackClick: () -> Unit
) {

    val uiState by catDetailsViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = catId) {
        catDetailsViewModel.getCatDetails(catId)
    }
    CatDetailsContent(
        uiState = uiState
    ) {
        onBackClick()
    }
}

@Composable
fun CatDetailsContent(
    uiState: CatDetailsState,
    onBackClick: () -> Unit
) {
    when {
        uiState.isLoading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        uiState.error != null -> {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(text = uiState.error)
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = onBackClick) {
                    Text("Return", fontSize = 16.sp)
                }
            }
        }

        uiState.catDetails != null -> {
            with(uiState.catDetails) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    AsyncImage(
                        image,
                        contentDescription = name,
                        placeholder = painterResource(R.drawable.search_off),
                        error = painterResource(R.drawable.search_off),
                        fallback = painterResource(R.drawable.search_off),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .height(300.dp)
                            .padding(10.dp)
                            .border(
                                width = 2.dp,
                                color = Color.Gray,
                                shape = RoundedCornerShape(10.dp)
                            )
                            .clip(RoundedCornerShape(10.dp))
                    )

                    Spacer(modifier = Modifier.width(5.dp))

                    Text(
                        text = name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp)
                            .align(Alignment.CenterHorizontally),
                        textAlign = TextAlign.Center,
                        color = Color.DarkGray,
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(modifier = Modifier.width(5.dp))

                    LazyRow(modifier = Modifier.padding(10.dp)) {
                        val temperamentItems = temperament.split(",")
                        items(temperamentItems) { item ->
                            Text(
                                text = item,
                                modifier = Modifier
                                    .border(1.dp, Color.LightGray, RoundedCornerShape(5.dp))
                                    .clip(RoundedCornerShape(10.dp)),
                                color = Color.Gray,
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                        }
                    }
                    DescriptionWithHeader("Description:", description)
                    DescriptionWithHeader("History:", history)
                    HighlightSection(
                        highlights = listOf(
                            Highlight(image = Icons.Rounded.HourglassBottom, lifeSpan),
                            Highlight(image = Icons.Outlined.Scale, "Weight"),
                            Highlight(image = Icons.Outlined.Height, "Height"),
                            Highlight(image = Icons.Outlined.Category, "Breed Group")
                        ), modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Button(onClick = onBackClick) {
                        Text(text = "Back")
                    }
                }
            }
        }
    }
}

@Composable
fun DescriptionWithHeader(header: String, description: String) {
    Text(
        text = header,
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        color = Color.DarkGray,
        style = MaterialTheme.typography.headlineSmall
    )
    Spacer(modifier = Modifier.width(5.dp))
    Text(
        text = description,
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        color = Color.Gray
    )
    Spacer(modifier = Modifier.width(5.dp))
}

@Composable
fun RoundImage(
    image: ImageVector,
    modifier: Modifier = Modifier
) {
    Icon(
        imageVector = image, contentDescription = null,
        modifier = modifier
            .aspectRatio(1f, matchHeightConstraintsFirst = true)
            .border(width = 1.dp, color = Color.LightGray, shape = CircleShape)
            .padding(3.dp)
            .clip(CircleShape)
    )
}

@Composable
fun HighlightSection(
    modifier: Modifier = Modifier,
    highlights: List<Highlight>
) {

    LazyRow(modifier = modifier) {
        items(highlights) { highlight ->
            HighlightItem(highlight)
        }
    }
}

@Composable
fun HighlightItem(highlight: Highlight) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.padding(end = 15.dp)
    ) {
        RoundImage(
            image = highlight.image,
            modifier = Modifier.size(70.dp)
        )
        Text(text = highlight.text, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center)
    }
}
