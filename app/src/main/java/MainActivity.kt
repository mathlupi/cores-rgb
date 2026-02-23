package com.example.coresrgb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    RgbColorApp()
                }
            }
        }
    }
}

@Composable
fun RgbColorApp() {
    var redChannel by remember { mutableStateOf("") }
    var greenChannel by remember { mutableStateOf("") }
    var blueChannel by remember { mutableStateOf("") }
    var displayColor by remember { mutableStateOf(Color.White) }
    var hexStringDisplay by remember { mutableStateOf("#FFFFFF") }

    fun isValidHexTyping(input: String): Boolean {
        if (input.length > 2) return false
        return input.all { it in '0'..'9' || it in 'A'..'F' || it in 'a'..'f' }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Criador de Cores RGB",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Insira até dois caracteres hexadecimais (0-9, A-F) para cada canal. Em seguida, crie sua cor!",
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = redChannel,
            onValueChange = { if (isValidHexTyping(it)) redChannel = it.uppercase() },
            label = { Text("Canal Vermelho") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = greenChannel,
            onValueChange = { if (isValidHexTyping(it)) greenChannel = it.uppercase() },
            label = { Text("Canal Verde") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = blueChannel,
            onValueChange = { if (isValidHexTyping(it)) blueChannel = it.uppercase() },
            label = { Text("Canal Azul") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val r = redChannel.padStart(2, '0').ifEmpty { "00" }
                val g = greenChannel.padStart(2, '0').ifEmpty { "00" }
                val b = blueChannel.padStart(2, '0').ifEmpty { "00" }

                val hexString = "#$r$g$b"
                hexStringDisplay = hexString

                displayColor = try {
                    Color(hexString.toColorInt())
                } catch (_: Exception) {
                    Color.White
                }
            },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("Criar Cor")
        }

        Spacer(modifier = Modifier.height(32.dp))

        Box(
            modifier = Modifier
                .size(150.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(displayColor)
                .border(2.dp, Color.Gray, RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = hexStringDisplay,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier
                    .background(Color.White.copy(alpha = 0.6f), RoundedCornerShape(4.dp))
                    .padding(4.dp)
            )
        }
    }
}