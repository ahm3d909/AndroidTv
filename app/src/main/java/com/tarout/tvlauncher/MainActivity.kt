
package com.tarout.tvlauncher

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class TvAppItem(
    val title: String,
    val packageName: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Color(0xFF0F1117)
            ) {
                TaroutTvHomeScreen()
            }
        }
    }
}

@Composable
fun TaroutTvHomeScreen() {
    val context = LocalContext.current
    val apps = listOf(
        TvAppItem("YouTube", "com.google.android.youtube.tv"),
        TvAppItem("Netflix", "com.netflix.ninja"),
        TvAppItem("Prime Video", "com.amazon.amazonvideo.livingroom"),
        TvAppItem("Settings", "com.android.tv.settings")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(36.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = "Tarout TV",
                color = Color.White,
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Google TV Launcher",
                color = Color(0xFF9AA4B2),
                fontSize = 16.sp
            )
        }

        Column {
            Text(
                text = "التطبيقات",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(16.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                items(apps) { app ->
                    Box(
                        modifier = Modifier
                            .width(210.dp)
                            .height(125.dp)
                            .background(Color(0xFF1C2130), RoundedCornerShape(16.dp))
                            .clickable {
                                val launchIntent = context.packageManager
                                    .getLaunchIntentForPackage(app.packageName)
                                if (launchIntent != null) {
                                    launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    context.startActivity(launchIntent)
                                }
                            }
                            .padding(20.dp),
                        contentAlignment = Alignment.BottomStart
                    ) {
                        Text(
                            text = app.title,
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }

        Text(
            text = "جاهز للتثبيت على شاشة TCL",
            color = Color(0xFF6E7787),
            fontSize = 14.sp
        )
    }
}
