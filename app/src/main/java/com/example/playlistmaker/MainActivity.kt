package com.example.playlistmaker

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import com.example.playlistmaker.ui.theme.PlaylistMakerTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PlaylistMakerTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary)
    ) {

        // Синяя верхняя часть
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp)
                .padding(16.dp)
        ) {
            Text(
                text = "Playlist Maker", color = Color.White, style = MaterialTheme.typography.titleLarge
            )
        }

        // Основная часть экрана
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 14.dp)
                .background(
                    MaterialTheme.colorScheme.background,
                    shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .padding(top = 8.dp)
        ) {

            MenuItem(
                title = "Поиск", icon = R.drawable.icon_search, onClick = {
                    context.startActivity(
                        Intent(context, SearchActivity::class.java)
                    )
                })

            MenuItem(
                title = "Плейлисты", R.drawable.icon_playlist, onClick = {
                    Toast.makeText(
                        context, "Нажата кнопка \"Плейлисты\"", Toast.LENGTH_SHORT
                    ).show()
                })

            MenuItem(
                title = "Избранное", R.drawable.icon_heart_stroke, onClick = {
                    Toast.makeText(
                        context, "Нажата кнопка \"Избранное\"", Toast.LENGTH_SHORT
                    ).show()
                })

            MenuItem(
                title = "Настройки", R.drawable.icon_settings, onClick = {
                    context.startActivity(
                        Intent(context, SettingsActivity::class.java)
                    )
                })
        }
    }
}

@Composable
fun MenuItem(
    title: String, @DrawableRes icon: Int, onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(66.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 28.dp)
            .padding(vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = title,
            tint = MaterialTheme.colorScheme.onBackground
        )

        Text(
            text = title,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp),
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.titleLarge
        )

        Icon(
            painter = painterResource(R.drawable.icon_chevron_right),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}