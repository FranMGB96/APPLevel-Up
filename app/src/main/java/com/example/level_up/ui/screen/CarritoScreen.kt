package com.example.level_up.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.level_up.data.EstadoApp
import com.example.level_up.ui.components.AppButton
import kotlinx.coroutines.delay

/**
 * `CarritoScreen` muestra los artículos en el carrito y gestiona el proceso de pago.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarritoScreen(onBack: () -> Unit) {
    val cartItems = EstadoApp.carrito
    val totalPrice = cartItems.sumOf { it.producto.precio * it.cantidad }

    var compraRealizada by rememberSaveable { mutableStateOf(false) }
    // Nuevo estado para controlar la visibilidad del diálogo de confirmación.
    var showDialog by rememberSaveable { mutableStateOf(false) }

    if (compraRealizada) {
        LaunchedEffect(Unit) {
            delay(3000)
            onBack()
        }
    }

    // Diálogo de confirmación para vaciar el carrito.
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Confirmar acción") },
            text = { Text("¿Estás seguro de que quieres vaciar el carrito?") },
            confirmButton = {
                Button(
                    onClick = {
                        EstadoApp.carrito.clear()
                        showDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                Button(
                    onClick = { showDialog = false }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MI CARRITO", fontWeight = FontWeight.Bold, color = Color(0xFF00FF00)) },
                navigationIcon = {
                    if (!compraRealizada) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = Color(0xFF00FF00))
                        }
                    }
                },
                actions = {
                    if (cartItems.isNotEmpty() && !compraRealizada) {
                        // El botón ahora muestra el diálogo en lugar de borrar directamente.
                        IconButton(onClick = { showDialog = true }) {
                            Icon(Icons.Default.Delete, contentDescription = "Vaciar Carrito", tint = Color.Gray)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        containerColor = Color.Black
    ) {
        if (compraRealizada) {
            Box(
                modifier = Modifier.fillMaxSize().padding(it),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "¡Gracias por su compra!",
                    color = Color(0xFF00FF00),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize().padding(it).padding(16.dp)
            ) {
                if (cartItems.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Tu carrito está vacío", color = Color.Gray, fontSize = 20.sp)
                    }
                } else {
                    LazyColumn(modifier = Modifier.weight(1f)) {
                        items(cartItems) { item ->
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(text = "${item.cantidad}x", fontSize = 18.sp, color = Color.White)
                                Spacer(modifier = Modifier.width(16.dp))
                                Text(text = item.producto.nombre, fontSize = 18.sp, color = Color.White, modifier = Modifier.weight(1f))
                                Text(text = "$${item.producto.precio * item.cantidad}", fontSize = 18.sp, color = Color(0xFF00FF00))
                            }
                        }
                    }

                    Divider(color = Color.Gray, thickness = 1.dp, modifier = Modifier.padding(vertical = 8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Total:", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("$${totalPrice}", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF00FF00))
                    }

                    Spacer(Modifier.height(24.dp))

                    AppButton(
                        text = "PAGAR",
                        enabled = cartItems.isNotEmpty(),
                        onClick = {
                            compraRealizada = true
                            EstadoApp.carrito.clear()
                        }
                    )
                }
            }
        }
    }
}
