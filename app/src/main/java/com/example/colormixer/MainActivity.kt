package com.example.colormixer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.colormixer.ui.theme.ColorMixerTheme

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ColorMixerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    var red by remember { mutableIntStateOf(0) }
                    var green by remember { mutableIntStateOf(0) }
                    var blue by remember { mutableIntStateOf(0) }
                    Column(modifier = Modifier.padding(innerPadding)) {
                        ColorSliders(
                            red = red,
                            green = green,
                            blue = blue,
                            redChange = { red = it },
                            greenChange = { green = it },
                            blueChange = { blue = it },
                            label = "Text"
                        )
                        val color = Color(red, green, blue)
                        val rgbColor = String.format("#%02X%02X%02X", red, green, blue)
                        Text(
                            text = "Selected Color " +
                                    "RGB Hex Code: $rgbColor",
                            color = Color.White,
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .background(color = color)

                        )
                    }
                }
            }
        }
    }

    @Composable
    fun ColorSliders(
        red: Int,
        green: Int,
        blue: Int,
        redChange: (Int) -> Unit,
        greenChange: (Int) -> Unit,
        blueChange: (Int) -> Unit,
        label: String,
    ) {
        Column {
            Slider(
                value = red.toFloat(),
                onValueChange = { redChange(it.toInt()) },
                valueRange = 0f..255f,
                colors = SliderDefaults.colors( thumbColor = Color.Red, activeTrackColor = Color.Red, inactiveTrackColor = Color.LightGray )
            )


                    Text(text = label)
                    Text(text = "Slider Color: $red")


                    Slider(
                        value = green.toFloat(),
                        onValueChange = { greenChange(it.toInt()) },
                        valueRange = 0f..255f,
                        colors = SliderDefaults.colors( thumbColor = Color.Green, activeTrackColor = Color.Green, inactiveTrackColor = Color.LightGray )
                    )
                    Text(text = label)
                    Text(text = "Slider Color: $green")


                    Slider(
                        value = blue.toFloat(),
                        onValueChange = { blueChange(it.toInt()) },
                        valueRange = 0f..255f,
                        colors = SliderDefaults.colors( thumbColor = Color.Blue, activeTrackColor = Color.Blue, inactiveTrackColor = Color.LightGray )
                    )
                    Text(text = label)
                    Text(text = "Slider Color: $blue")

                }
        }

        @Preview(showBackground = true)
        @Composable
        fun GreetingPreview() {
            ColorMixerTheme() {
                ColorSliders(
                    red = 0,
                    green = 0,
                    blue = 0,
                    redChange = {},
                    greenChange = {},
                    blueChange = {},
                    label = "Text"
                )
            }
        }
    }