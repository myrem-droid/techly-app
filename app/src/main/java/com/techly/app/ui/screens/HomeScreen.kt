package com.techly.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techly.app.data.DemoPostRepository
import com.techly.app.domain.model.MediaType
import com.techly.app.domain.model.Post

@Composable
fun HomeScreen() {
    val posts = DemoPostRepository().getFeed()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                Text("TECHLY", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "Tecnología, ideas y comunidad.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(Modifier.height(12.dp))
                AssistChip(onClick = {}, label = { Text("Para ti · Siguiendo") })
            }
        }
        items(posts, key = { it.id }) { post -> PostCard(post) }
    }
}

@Composable
private fun PostCard(post: Post) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(post.author, style = MaterialTheme.typography.titleSmall)
                Text(post.handle, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Text(post.category, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
            Text(post.message, style = MaterialTheme.typography.bodyMedium)

            when (post.mediaType) {
                MediaType.IMAGE -> MediaPreview("Vista previa de imagen")
                MediaType.VIDEO -> MediaPreview("▶  Vista previa de video · Toca para abrir")
                MediaType.NONE -> Unit
            }

            Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                Text("♡ ${post.likes}", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("○ ${post.comments} comentarios", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun MediaPreview(label: String) {
    Card(
        modifier = Modifier.fillMaxWidth().height(150.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
