package com.tappingcorp.pianostudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PianoStudioApp()
        }
    }
}

@Composable
fun PianoStudioApp() {
    val notes = listOf(
        "1" to "Do",
        "2" to "Re",
        "3" to "Mi",
        "4" to "Fa",
        "5" to "Sol",
        "6" to "La",
        "7" to "Si"
    )
    var activeKey by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0B0E0D))
            .padding(12.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Tapping Piano Studio",
                color = Color(0xFF22C55E),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = activeKey?.let { "Nota activa: $it" } ?: "Toca una tecla",
                color = Color(0xFFE5E7EB),
                fontSize = 14.sp
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            notes.forEach { (num, name) ->
                val isSelected = activeKey == "$num ($name)"
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(if (isSelected) Color(0xFF22C55E) else Color(0xFFF3F4F6))
                        .clickable { activeKey = "$num ($name)" }
                        .padding(bottom = 12.dp),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = num,
                            color = Color(0xFF0B0E0D),
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = name,
                            color = Color(0xFF111827),
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}
