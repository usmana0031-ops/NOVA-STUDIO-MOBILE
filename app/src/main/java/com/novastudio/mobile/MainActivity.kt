
package com.novastudio.mobile

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

private val Night = Color(0xFF080A12)
private val Panel = Color(0xFF151A2B)
private val Gold = Color(0xFFFFC857)
private val Violet = Color(0xFF8B5CF6)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NovaStudioApp() }
    }
}

@Composable
private fun NovaStudioApp() {
    var selectedVideo by remember { mutableStateOf<Uri?>(null) }
    val picker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri -> selectedVideo = uri }

    MaterialTheme {
        Surface(Modifier.fillMaxSize(), color = Night) {
            Column(
                Modifier.fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("NOVA", color = Gold, fontSize = 30.sp,
                            fontWeight = FontWeight.Black)
                        Text("STUDIO MOBILE", color = Color.White,
                            fontSize = 13.sp, letterSpacing = 3.sp)
                    }
                    Text("BETA 0.1", color = Violet, fontWeight = FontWeight.Bold)
                }

                Card(
                    Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Panel),
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text("YOUR CREATIVE WORKSPACE",
                            color = Color.White, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text("Import a clip and preview it.",
                            color = Color.LightGray, fontSize = 13.sp)
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { picker.launch(arrayOf("video/*")) },
                            Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Violet
                            )
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null)
                            Text("  Import Video")
                        }
                    }
                }

                Text("PREVIEW", color = Gold, fontWeight = FontWeight.Bold)

                Card(
                    Modifier.fillMaxWidth().weight(1f),
                    colors = CardDefaults.cardColors(containerColor = Panel)
                ) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        if (selectedVideo != null) {
                            VideoPreview(selectedVideo!!)
                        } else {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.Movie, null,
                                    tint = Violet, modifier = Modifier.size(52.dp))
                                Text("No video selected", color = Color.White)
                                Text("Tap Import Video to begin",
                                    color = Color.LightGray, fontSize = 12.sp)
                            }
                        }
                    }
                }

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    listOf("CUT", "AUDIO", "TEXT", "EXPORT").forEach {
                        Text(it, color = Gold, fontSize = 11.sp,
                            fontWeight = FontWeight.Bold)
                    }
                }
                Text("NOVA STUDIO • Foundation build",
                    color = Color.LightGray, fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun VideoPreview(uri: Uri) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val player = remember(uri) {
        ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri(uri))
            prepare()
        }
    }
    DisposableEffect(player) {
        onDispose { player.release() }
    }
    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { ctx ->
            PlayerView(ctx).apply {
                this.player = player
                useController = true
            }
        },
        update = { it.player = player }
    )
}
