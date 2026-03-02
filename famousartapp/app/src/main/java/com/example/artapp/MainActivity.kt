package com.example.artapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ArtSpaceApp()
            }
        }
    }
}

data class Artwork(
    @DrawableRes val imageRes: Int,
    @StringRes val titleRes: Int,
    @StringRes val artistYearRes: Int
)

@Composable
fun ArtSpaceApp(modifier: Modifier = Modifier) {

    val artworks = listOf(
        Artwork(R.drawable.artwork1, R.string.artwork1_title, R.string.artwork1_artist_year),
        Artwork(R.drawable.artwork2, R.string.artwork2_title, R.string.artwork2_artist_year),
        Artwork(R.drawable.artwork3, R.string.artwork3_title, R.string.artwork3_artist_year)
    )

    var index by remember { mutableIntStateOf(0) }
    val current = artworks[index]

    Surface(modifier = modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Card(
                shape = RoundedCornerShape(4.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Image(
                    painter = painterResource(id = current.imageRes),
                    contentDescription = stringResource(current.titleRes),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(32.dp)
                        .width(310.dp)
                        .height(350.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))


            Card(
                shape = RoundedCornerShape(4.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                modifier = Modifier.width(320.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = stringResource(current.titleRes),
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(current.artistYearRes),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))


            Row(
                modifier = Modifier.width(320.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Button(
                    onClick = {
                        index = if (index == 0) artworks.lastIndex else index - 1
                    },
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .width(140.dp)
                        .height(40.dp)
                ) {
                    Text(text = stringResource(R.string.previous))
                }

                Button(
                    onClick = {
                        index = if (index == artworks.lastIndex) 0 else index + 1
                    },
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .width(140.dp)
                        .height(40.dp)
                ) {
                    Text(text = stringResource(R.string.next))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpaceAppPreview() {
    MaterialTheme {
        ArtSpaceApp()
    }
}