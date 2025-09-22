package com.example.masodik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.masodik.ui.theme.MasodikTheme
import kotlin.compareTo
import kotlin.random.Random
import kotlin.text.toFloat
import kotlin.text.toInt
import kotlin.times

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MasodikTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ColorSliders(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ColorSliders(modifier: Modifier = Modifier) {
    var red by remember { mutableIntStateOf(255) }
    var green by remember { mutableIntStateOf(255) }
    var blue by remember { mutableIntStateOf(255) }

    val previewColor = Color(red, green, blue)
    var osszeg = red + green + blue

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Color preview column
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(previewColor),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Szín",
                fontSize = 20.sp,
                color = if (osszeg < 200) Color.White else Color.Black
            )
        }

        Spacer(Modifier.height(32.dp))

        // Sliders column
        Text(
            text = "R: $red, G: $green, B: $blue",
            fontSize = 25.sp
        )
        Spacer(Modifier.height(16.dp))
        Text("Prios")
        Slider(
            value = red.toFloat(),
            onValueChange = { red = it.toInt() },
            valueRange = 0f..255f,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
        Text("Zöld")
        Slider(
            value = green.toFloat(),
            onValueChange = { green = it.toInt() },
            valueRange = 0f..255f,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
        Text("Kék")
        Slider(
            value = blue.toFloat(),
            onValueChange = { blue = it.toInt() },
            valueRange = 0f..255f,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
    }
}

