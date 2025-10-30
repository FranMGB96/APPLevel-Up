package com.example.level_up.ui.screen

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.level_up.data.EstadoApp
import com.example.level_up.ui.components.AppButton
import com.example.level_up.viewmodel.SelectorImagenViewModel

/**
 * `PerfilScreen` muestra la información del usuario y permite cambiar la foto de perfil.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilScreen(
    onBack: () -> Unit,
    onLogout: () -> Unit,
    onLocation: () -> Unit, // Nuevo parámetro para navegar a la pantalla de ubicación.
    imagenViewModel: SelectorImagenViewModel = viewModel()
) {
    val user = EstadoApp.usuarioActual.value

    val lanzadorGaleria = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri ->
            imagenViewModel.asignarUriImagen(uri?.toString())
        }
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MI PERFIL", fontWeight = FontWeight.Bold, color = Color(0xFF00FF00)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = Color(0xFF00FF00))
                    }
                },
                actions = {
                    IconButton(onClick = onLogout) {
                        Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Cerrar Sesión", tint = Color.Gray)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        containerColor = Color.Black
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(it).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.fillMaxWidth()
                    .border(2.dp, Color(0xFF00FF00), RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0A0A0A))
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF0A0A0A))
                            .border(2.dp, Color(0xFF00FF00), CircleShape)
                            .clickable { lanzadorGaleria.launch("image/*") },
                        contentAlignment = Alignment.Center
                    ) {
                        if (imagenViewModel.uriImagen != null) {
                            AsyncImage(
                                model = imagenViewModel.uriImagen,
                                contentDescription = "Imagen de perfil seleccionada",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Text(
                                user?.nombre?.first()?.uppercase() ?: "U",
                                fontSize = 50.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF00FF00)
                            )
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    Text(user?.nombre ?: "", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text(user?.email ?: "", fontSize = 16.sp, color = Color.Gray)
                }
            }

            Spacer(Modifier.height(24.dp))

            // Botón para ir a la pantalla de ubicación.
            Button(onClick = onLocation) {
                Icon(Icons.Default.LocationOn, contentDescription = "Icono de ubicación")
                Spacer(Modifier.width(8.dp))
                Text("VER UBICACIÓN")
            }

            Spacer(Modifier.weight(1f))

            AppButton(
                text = "CERRAR SESIÓN",
                onClick = onLogout,
                color = Color.Red
            )
        }
    }
}
