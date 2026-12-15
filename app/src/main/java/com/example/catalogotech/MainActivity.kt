package com.example.catalogotech

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import coil.compose.AsyncImage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppNavegacion()
            }
        }
    }
}

// ---------------------------------------------------
// 1. MODELO DE DATOS (Data Class) Y COLECCIÓN
// ---------------------------------------------------
data class Producto(
    val id: Int,
    val nombre: String,
    val categoria: String,
    val precio: Double,
    val calificacion: Double,
    val destacado: Boolean,
    val imagenUrl: String,
    val descripcion: String
)

val listaProductos = listOf(
    Producto(
        id = 1,
        nombre = "Laptop Ultrabook Pro 14\"",
        categoria = "Computadoras",
        precio = 1150.00,
        calificacion = 4.9,
        destacado = true,
        imagenUrl = "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=800",
        descripcion = "Procesador de última generación, 16 GB de RAM, SSD NVMe de 512 GB y pantalla IPS antirreflejo ideal para programación y diseño."
    ),
    Producto(
        id = 2,
        nombre = "Audífonos Bluetooth ANC",
        categoria = "Audio",
        precio = 185.50,
        calificacion = 4.7,
        destacado = true,
        imagenUrl = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=800",
        descripcion = "Cancelación activa de ruido, hasta 35 horas de batería continua y almohadillas ergonómicas con carga rápida USB-C."
    ),
    Producto(
        id = 3,
        nombre = "Teclado Mecánico RGB",
        categoria = "Periféricos",
        precio = 89.99,
        calificacion = 4.8,
        destacado = true,
        imagenUrl = "https://images.unsplash.com/photo-1595225476474-87563907a212?w=800",
        descripcion = "Switches táctiles silenciosos, estructura de aluminio anodizado, retroiluminación personalizable y formato compacto 75%."
    ),
    Producto(
        id = 4,
        nombre = "Monitor 27\" 4K UHD",
        categoria = "Monitores",
        precio = 340.00,
        calificacion = 4.6,
        destacado = false,
        imagenUrl = "https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?w=800",
        descripcion = "Panel IPS con 99% sRGB, tasa de refresco de 75 Hz, puertos HDMI/DisplayPort y soporte ajustable en altura."
    ),
    Producto(
        id = 5,
        nombre = "Mouse Inalámbrico Ergonómico",
        categoria = "Periféricos",
        precio = 54.00,
        calificacion = 4.8,
        destacado = false,
        imagenUrl = "https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=800",
        descripcion = "Sensor óptico de alta precisión hasta 4000 DPI, conexión dual Bluetooth/USB y botones laterales programables."
    ),
    Producto(
        id = 6,
        nombre = "Smartwatch Deportivo GPS",
        categoria = "Wearables",
        precio = 210.00,
        calificacion = 4.5,
        destacado = true,
        imagenUrl = "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=800",
        descripcion = "Monitoreo cardíaco 24/7, resistencia al agua 5 ATM, GPS integrado y pantalla AMOLED siempre activa."
    )
)

// ---------------------------------------------------
// 2. COMPONENTES REUTILIZABLES (ItemCard)
// ---------------------------------------------------
@Composable
fun ProductoCardHorizontal(
    producto: Producto,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(190.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column {
            AsyncImage(
                model = producto.imagenUrl,
                contentDescription = producto.nombre,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
            )
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$${String.format("%.2f", producto.precio)}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
fun ProductoCardVertical(
    producto: Producto,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = producto.imagenUrl,
                contentDescription = producto.nombre,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(84.dp)
                    .clip(RoundedCornerShape(10.dp))
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = producto.categoria,
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$${String.format("%.2f", producto.precio)}",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Calificación",
                            tint = Color(0xFFFFB300),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = producto.calificacion.toString(),
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

// ---------------------------------------------------
// 3. PANTALLA PRINCIPAL (LazyRow + LazyColumn)
// ---------------------------------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLista(
    navController: NavController,
    productos: List<Producto>
) {
    val destacados = remember(productos) { productos.filter { it.destacado } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TechStore Catálogo", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Sección horizontal con LazyRow
            item(key = "seccion_destacados") {
                Text(
                    text = "Destacados.",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = destacados,
                        key = { "row_${it.id}" }
                    ) { producto ->
                        ProductoCardHorizontal(producto = producto) {
                            navController.navigate("detalle/${producto.id}")
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Todos los productos",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            // Sección vertical con LazyColumn
            items(
                items = productos,
                key = { "col_${it.id}" }
            ) { producto ->
                ProductoCardVertical(producto = producto) {
                    navController.navigate("detalle/${producto.id}")
                }
            }
        }
    }
}

// ---------------------------------------------------
// 4. PANTALLA DE DETALLE
// ---------------------------------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalle(
    productoId: Int,
    productos: List<Producto>,
    navController: NavController
) {
    val producto = productos.find { it.id == productoId }

    if (producto != null) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(producto.nombre, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Regresar"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                        navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                AsyncImage(
                    model = producto.imagenUrl,
                    contentDescription = producto.nombre,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .clip(RoundedCornerShape(16.dp))
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = producto.categoria,
                            style = MaterialTheme.typography.labelMedium,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color(0xFFFFB300),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${producto.calificacion} / 5.0",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "$${String.format("%.2f", producto.precio)} USD",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Descripción",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = producto.descripcion,
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text("Volver al catálogo", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// ---------------------------------------------------
// 5. CONTROLADOR DE NAVEGACIÓN (NavHost)
// ---------------------------------------------------
@Composable
fun AppNavegacion() {
    val navController = rememberNavController()
    val productos = remember { listaProductos }

    NavHost(
        navController = navController,
        startDestination = "lista"
    ) {
        composable("lista") {
            PantallaLista(navController = navController, productos = productos)
        }
        composable(
            route = "detalle/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val productoId = backStackEntry.arguments?.getInt("id") ?: 0
            PantallaDetalle(
                productoId = productoId,
                productos = productos,
                navController = navController
            )
        }
    }
}