package navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.affirmations.navigation.AppRoutes

sealed class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    object Screen1 : BottomNavItem(AppRoutes.Screen1, "Inicio", Icons.Filled.Home)
    object Screen2 : BottomNavItem(AppRoutes.Screen2, "Lista", Icons.Filled.List)
    object Screen3 : BottomNavItem(AppRoutes.Screen3, "Perfil", Icons.Filled.Person)
}
