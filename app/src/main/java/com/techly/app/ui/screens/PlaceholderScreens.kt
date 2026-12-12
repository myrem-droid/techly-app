package com.techly.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
private fun FeaturePlaceholder(title: String, description: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(10.dp))
        Text(description, style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun VideosScreen() = FeaturePlaceholder(
    "Videos",
    "Aquí irá el feed vertical. La reproducción automática estará limitada a esta sección."
)

@Composable
fun CommunitiesScreen() = FeaturePlaceholder(
    "Comunidades",
    "Comunidades públicas y privadas para preguntas, debates, respuestas y código."
)

@Composable
fun CreateScreen() = FeaturePlaceholder(
    "Crear publicación",
    "Podrás publicar texto, imágenes, videos y snippets de código."
)

@Composable
fun ProfileScreen() = FeaturePlaceholder(
    "Tu perfil",
    "Aquí estarán tu información, publicaciones, proyectos y guardados."
)
