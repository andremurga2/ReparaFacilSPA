package com.example.reparafacil.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ProfileScreen(navController: NavController) {
    // TODO: Consumir /auth/me y mostrar datos.
    // TODO: Implementar picker de imagen: usar ActivityResultLauncher para cámara y galería.
    // Guardar la URI en DataStore (SessionManager o un StorageManager) y mostrarla offline.
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Perfil",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Placeholder para imagen
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))
        ) {
            Text(
                text = "Avatar",
                modifier = Modifier.align(Alignment.Center)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { /* abrir galería o cámara */ }) {
            Text("Cambiar foto")
        }
    }
}
