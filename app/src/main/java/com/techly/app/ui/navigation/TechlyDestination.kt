package com.techly.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddBox
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.ui.graphics.vector.ImageVector

sealed class TechlyDestination(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    data object Home : TechlyDestination("home", "Inicio", Icons.Filled.Home)
    data object Videos : TechlyDestination("videos", "Videos", Icons.Filled.PlayCircle)
    data object Communities : TechlyDestination("communities", "Comunidades", Icons.Filled.Groups)
    data object Create : TechlyDestination("create", "Crear", Icons.Filled.AddBox)
    data object Profile : TechlyDestination("profile", "Perfil", Icons.Filled.Person)

    companion object {
        val items = listOf(Home, Videos, Communities, Create, Profile)
    }
}
