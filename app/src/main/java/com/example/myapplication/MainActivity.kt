package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.text.style.TextAlign

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NewsScreen()
        }
    }
}

data class News(
    val category: String,
    val title: String,
    val description: String,
    val image: Int
)

@Composable
fun NewsScreen() {

    val newsList = listOf(

        News(
            category = "Music",
            title = "New Album Released",
            description = "Global pop star surprises fans with new release.",
            image = R.drawable.music_note
        ),

        News(
            category = "Sports",
            title = "Championship Final Tonight",
            description = "Two rivals face off in the national final.",
            image = R.drawable.soccer_ball
        ),

        News(
            category = "Weather",
            title = "Heavy Rain Expected",
            description = "Storm warning issued for the weekend.",
            image = R.drawable.weather_cloud
        ),

        News(
            category = "Celebrity",
            title = "Award Show Highlights",
            description = "Famous actor wins Best Performance award.",
            image = R.drawable.celebrity_star
        ),

        News(
            category = "Business",
            title = "Stock Market Update",
            description = "Markets close higher after tech rally.",
            image = R.drawable.business_briefcase
        )
    )


    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {

        item {
            Text(
                text = "NEWS",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp, bottom = 16.dp),
                textAlign = TextAlign.Center
            )
        }

        itemsIndexed(newsList) { index, news ->
            NewsItem(news)

            if (index < newsList.lastIndex) {
                HorizontalDivider(thickness = 1.dp)
            }
        }
    }
}

@Composable
fun NewsItem(news: News) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Image(
            painter = painterResource(id = news.image),
            contentDescription = null,
            modifier = Modifier.size(60.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column {

            Text(
                text = news.title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = news.description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
