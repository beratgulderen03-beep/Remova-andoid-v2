
package com.remova.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF071426)
private val Blue = Color(0xFF168BFF)
private val White = Color(0xFFFFFFFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                RemoteScreen()
            }
        }
    }
}

@Composable
fun RemoteScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Navy)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "REMOVA",
            color = Blue,
            fontSize = 30.sp
        )

        Text(
            text = "Your TV. Your Control.",
            color = White,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button(onClick = {}) {
            Text("TV ARA")
        }

        Text(
            text = "TV bağlantısı bekleniyor",
            color = White,
            modifier = Modifier.padding(15.dp)
        )

        Spacer(modifier = Modifier.height(15.dp))

        listOf(
            listOf("▲"),
            listOf("◀", "OK", "▶"),
            listOf("▼")
        ).forEach { line ->
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                line.forEach { key ->
                    Button(
                        onClick = {},
                        modifier = Modifier
                            .padding(5.dp)
                            .size(85.dp),
                        shape = CircleShape
                    ) {
                        Text(key, fontSize = 20.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        Row {
            Button(onClick = {}) { Text("SES -") }
            Spacer(modifier = Modifier.width(12.dp))
            Button(onClick = {}) { Text("SESSİZ") }
            Spacer(modifier = Modifier.width(12.dp))
            Button(onClick = {}) { Text("SES +") }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row {
            Button(onClick = {}) { Text("KANAL -") }
            Spacer(modifier = Modifier.width(12.dp))
            Button(onClick = {}) { Text("KANAL +") }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "YouTube • Netflix • Ayarlar",
            color = Blue
        )
    }
}
