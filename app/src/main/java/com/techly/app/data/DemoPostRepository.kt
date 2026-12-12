package com.techly.app.data

import com.techly.app.domain.model.MediaType
import com.techly.app.domain.model.Post

/**
 * Temporary local data source.
 * It will be replaced by a Supabase-backed repository in a later milestone.
 */
class DemoPostRepository {
    fun getFeed(): List<Post> = listOf(
        Post(
            id = "post-001",
            author = "TECHLY",
            handle = "@techly",
            category = "Comunidad",
            message = "Bienvenido a TECHLY. Un espacio para compartir proyectos, aprender y conversar sobre tecnología.",
            likes = 128,
            comments = 24
        ),
        Post(
            id = "post-002",
            author = "CodeLab",
            handle = "@codelab",
            category = "Desarrollo",
            message = "¿Qué estás construyendo esta semana? Comparte tus avances y los desafíos que estás resolviendo.",
            likes = 86,
            comments = 13,
            mediaType = MediaType.IMAGE
        ),
        Post(
            id = "post-003",
            author = "DevClips",
            handle = "@devclips",
            category = "Video",
            message = "Un vistazo rápido a un setup de desarrollo. Toca la vista previa para abrir el video.",
            likes = 52,
            comments = 8,
            mediaType = MediaType.VIDEO
        )
    )
}
