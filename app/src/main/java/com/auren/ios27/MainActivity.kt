package com.auren.ios27

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { IOS27Preview() } }
    }
}

@Composable
private fun IOS27Preview() {
    val ink = Color(0xFF18212B)
    val wallpaper = Brush.verticalGradient(
        listOf(Color(0xFF8DBCE0), Color(0xFFB8C9E6), Color(0xFFE6C8D7))
    )
    Surface(Modifier.fillMaxSize()) {
        Column(
            Modifier.fillMaxSize().background(wallpaper).padding(horizontal = 22.dp, vertical = 26.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("9:41", color = ink, fontWeight = FontWeight.SemiBold)
                Text("●  ▮  ▰", color = ink, fontSize = 12.sp)
            }
            Spacer(Modifier.height(38.dp))
            Text("Tuesday, December 16", color = ink, fontSize = 16.sp)
            Text("9:41", color = ink, fontSize = 64.sp, fontWeight = FontWeight.Light)
            Spacer(Modifier.height(28.dp))
            val labels = listOf(
                listOf("Phone", "Messages", "Camera", "Photos"),
                listOf("Calendar", "Weather", "Maps", "Clock"),
                listOf("Notes", "Music", "Files", "Settings")
            )
            labels.forEach { row ->
                Row(Modifier.fillMaxWidth().padding(bottom = 20.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    row.forEachIndexed { index, name -> PreviewIcon(name, index) }
                }
            }
            Spacer(Modifier.weight(1f))
            Row(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
                    .background(Color.White.copy(alpha = 0.38f)).padding(13.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                listOf("Phone", "Browser", "Messages", "Camera").forEachIndexed { i, name ->
                    PreviewIcon(name, i, compact = true)
                }
            }
            Spacer(Modifier.height(24.dp))
            Text("IOS-27 • Visual prototype", Modifier.align(Alignment.CenterHorizontally), color = ink.copy(alpha = .7f), fontSize = 10.sp)
        }
    }
}

@Composable
private fun PreviewIcon(name: String, index: Int, compact: Boolean = false) {
    val colors = listOf(Color(0xFF25A85A), Color(0xFF2586D8), Color(0xFF596675), Color(0xFF9A83D4))
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier.size(if (compact) 48.dp else 58.dp)
                .clip(RoundedCornerShape(if (compact) 15.dp else 18.dp))
                .background(colors[index % colors.size]),
            contentAlignment = Alignment.Center
        ) {
            Text(name.take(1), color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        }
        if (!compact) {
            Spacer(Modifier.height(5.dp))
            Text(name, color = Color(0xFF18212B), fontSize = 11.sp)
        }
    }
}
