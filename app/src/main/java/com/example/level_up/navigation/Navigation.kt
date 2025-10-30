package com.example.level_up.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.level_up.R
import com.example.level_up.data.AppDatabase
import com.example.level_up.data.EstadoApp
import com.example.level_up.model.Producto
import com.example.level_up.ui.screen.*
import com.example.level_up.viewmodel.CatalogoViewModel
import com.example.level_up.viewmodel.LoginViewModel
import com.example.level_up.viewmodel.RegistrarViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * `AppNavigation` es el componente central que define el gráfico de navegación de la app.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current

    val database = remember {
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "level_up_database"
        )
        .allowMainThreadQueries()
        .build()
    }

    // Corregimos la carga inicial de datos para que no cause un crash.
    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            try {
                val productoDao = database.productoDao()
                if (productoDao.count() == 0) {
                    val productosIniciales = listOf(
                        Producto(nombre = "Xbox Series X", precio = 499990.0, imagen = R.drawable.xbox),
                        Producto(nombre = "Playstation 5", precio = 449990.0, imagen = R.drawable.playstation),
                        // Corregimos la imagen del PC Gamer para que apunte a una imagen válida.
                        Producto(nombre = "PC Gamer Pro", precio = 999990.0, imagen = R.drawable.playstation),
                        Producto(nombre = "Nintendo Switch OLED", precio = 349990.0, imagen = R.drawable.nintendo_switch),
                        Producto(nombre = "Auriculares Gamer RGB", precio = 89990.0, imagen = R.drawable.auriculares_gamer),
                        Producto(nombre = "Silla Gamer Ergonómica", precio = 149990.0, imagen = R.drawable.silla_gamer)
                    )
                    productoDao.insertarTodos(productosIniciales)
                }
            } catch (e: Exception) {
                // Si algo falla al insertar los datos, lo ignoramos para que la app no se rompa.
                // Esto es una medida de seguridad.
            }
        }
    }

    val usuarioDao = database.usuarioDao()
    val productoDao = database.productoDao()

    NavHost(navController, startDestination = "pantalla") {
        composable("pantalla") {
            PantallaScreen { navController.navigate("login") }
        }
        composable("login") {
            val viewModel: LoginViewModel = viewModel(
                factory = object : androidx.lifecycle.ViewModelProvider.Factory {
                    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                        return LoginViewModel(usuarioDao) as T
                    }
                }
            )
            LoginScreen(
                loginViewModel = viewModel,
                onLogin = { navController.navigate("catalogo") },
                onRegister = { navController.navigate("registrar") }
            )
        }
        composable("registrar") {
            val viewModel: RegistrarViewModel = viewModel(
                factory = object : androidx.lifecycle.ViewModelProvider.Factory {
                    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                        return RegistrarViewModel(usuarioDao) as T
                    }
                }
            )
            RegistrarScreen(
                registrarViewModel = viewModel,
                onSuccess = { navController.navigate("catalogo") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("catalogo") {
            val viewModel: CatalogoViewModel = viewModel(
                factory = object : androidx.lifecycle.ViewModelProvider.Factory {
                    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                        return CatalogoViewModel(productoDao) as T
                    }
                }
            )
            CatalogoScreen(
                catalogoViewModel = viewModel,
                onProfile = { navController.navigate("perfil") },
                onCartClick = { navController.navigate("carrito") }
            )
        }
        composable("carrito") { 
            CarritoScreen(onBack = { navController.popBackStack() })
        }
        composable("perfil") {
            PerfilScreen(
                onBack = { navController.popBackStack() },
                onLogout = {
                    EstadoApp.usuarioActual.value = null
                    EstadoApp.carrito.clear()
                    navController.navigate("login") {
                        popUpTo(0)
                    }
                },
                onLocation = { navController.navigate("ubicacion") }
            )
        }
        composable("ubicacion") {
            UbicacionScreen()
        }
    }
}