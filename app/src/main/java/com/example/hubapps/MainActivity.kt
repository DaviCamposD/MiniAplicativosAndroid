package com.example.hubapps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class Tela {
    MENU, CONTADOR, CONVERSOR, DADO
}

@Composable
fun TelaMenu(onNavegar: (Tela) -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Hub de Exercícios Compose",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E3A8A)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { onNavegar(Tela.CONTADOR) },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("1. Contador de Cliques")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { onNavegar(Tela.CONVERSOR) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF0284C7)
            )
        ) {
            Text("2. Conversor de Temperatura")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { onNavegar(Tela.DADO) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF059669)
            )
        ) {
            Text("3. Dado Virtual")
        }
    }
}

@Composable
fun TelaContador(onVoltar: () -> Unit) {

    var cliques by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Contador de Cliques",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Cliques: $cliques",
            fontSize = 36.sp,
            color = Color(0xFF3B82F6)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { cliques++ }
        ) {
            Text("Incrementar (+1)")
        }

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

@Composable
fun TelaConversor(onVoltar: () -> Unit) {

    var celsius by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Conversor de Temperatura",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = celsius,
            onValueChange = { celsius = it },
            label = { Text("Temperatura em °C") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                val c = celsius.toDoubleOrNull()

                if (c != null) {
                    val f = (c * 9 / 5) + 32
                    resultado = "%.1f °F".format(f)
                } else {
                    resultado = "Valor inválido"
                }
            }
        ) {
            Text("Converter")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = resultado,
            fontSize = 24.sp,
            color = Color.Red
        )

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

@Composable
fun TelaDado(onVoltar: () -> Unit) {

    var numero by remember { mutableStateOf(1) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Dado Virtual",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = numero.toString(),
            fontSize = 60.sp,
            color = Color(0xFF059669)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                numero = (1..6).random()
            }
        ) {
            Text("Lançar Dado")
        }

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var telaAtual by remember {
                mutableStateOf(Tela.MENU)
            }

            when (telaAtual) {

                Tela.MENU -> TelaMenu(
                    onNavegar = { destino ->
                        telaAtual = destino
                    }
                )

                Tela.CONTADOR -> TelaContador(
                    onVoltar = {
                        telaAtual = Tela.MENU
                    }
                )

                Tela.CONVERSOR -> TelaConversor(
                    onVoltar = {
                        telaAtual = Tela.MENU
                    }
                )

                Tela.DADO -> TelaDado(
                    onVoltar = {
                        telaAtual = Tela.MENU
                    }
                )
            }
        }
    }
}