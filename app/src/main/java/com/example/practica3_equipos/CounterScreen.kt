package com.example.practica3_equipos

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CounterScreen(vm: ScoreViewModel = viewModel()) {
    val uiState by vm.uiState.collectAsState()

    Row(modifier = Modifier.fillMaxHeight(1.0f)) {

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(1.0f)
                .background(Color.Red)
                .padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.equipo_rojo),
                contentDescription = "Equipo Rojo",
                modifier = Modifier.size(150.dp)
            )
            Text(text = "Goles: ${uiState.scoreRed}", color = Color.White)

            Button(onClick = { vm.addPointRed() }) {
                Text(text = "Sumar")
            }
            Button(onClick = { vm.subtractPointRed() }) {
                Text(text = "Restar")
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(1.0f)
                .background(Color.Blue)
                .padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.equipo_azul),
                contentDescription = "Equipo Azul",
                modifier = Modifier.size(150.dp)
            )
            Text(text = "Goles: ${uiState.scoreBlue}", color = Color.White)

            Button(onClick = { vm.addPointBlue() }) {
                Text(text = "Sumar")
            }
            Button(onClick = { vm.subtractPointBlue() }) {
                Text(text = "Restar")
            }
        }
    }
}