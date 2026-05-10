package com.example.marketplace.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.marketplace.model.Product
import com.example.marketplace.ui.MarketViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: MarketViewModel = viewModel()) {
    var currentScreen by remember { mutableStateOf("home") }
    // State baru untuk menyimpan produk mana yang sedang diklik/diedit
    var selectedProduct by remember { mutableStateOf<Product?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                title = {
                    val titleText = when (currentScreen) {
                        "add" -> "Tambah Produk"
                        "edit" -> "Edit Produk"
                        "detail" -> "Detail Produk"
                        "edit_profile" -> "Edit Profil"
                        "profile" -> "Profil Saya"
                        else -> "MarketSiswa"
                    }
                    Text(titleText, fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    if (currentScreen != "home" && currentScreen != "profile") {
                        IconButton(onClick = { currentScreen = "home" }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    }
                }
            )
        },
        bottomBar = {
            if (currentScreen == "home" || currentScreen == "profile") {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentScreen == "home",
                        onClick = { currentScreen = "home" },
                        label = { Text("Home") },
                        icon = { Icon(Icons.Default.Home, contentDescription = null) }
                    )
                    NavigationBarItem(
                        selected = currentScreen == "profile",
                        onClick = { currentScreen = "profile" },
                        label = { Text("Profile") },
                        icon = { Icon(Icons.Default.Person, contentDescription = null) }
                    )
                }
            }
        },
        floatingActionButton = {
            if (currentScreen == "home") {
                ExtendedFloatingActionButton(
                    onClick = { currentScreen = "add" },
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Jual")
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                "home" -> HomeScreen(
                    userName = viewModel.userProfile.name,
                    products = viewModel.productList,
                    onDelete = { product ->
                        viewModel.removeProduct(product)
                        scope.launch { snackbarHostState.showSnackbar("${product.name} dihapus") }
                    },
                    onEdit = { product ->
                        selectedProduct = product
                        currentScreen = "edit"
                    },
                    onProductClick = { product ->
                        selectedProduct = product
                        currentScreen = "detail"
                    }
                )
                "add" -> AddProductScreen(
                    onProductAdded = { newProduct ->
                        viewModel.addProduct(newProduct)
                        scope.launch {
                            currentScreen = "home"
                            snackbarHostState.showSnackbar("Produk berhasil ditambahkan!")
                        }
                    }
                )
                "edit" -> {
                    selectedProduct?.let { productToEdit ->
                        EditProductScreen(
                            product = productToEdit,
                            onProductUpdated = { updatedProduct ->
                                viewModel.updateProduct(updatedProduct)
                                scope.launch {
                                    currentScreen = "home"
                                    snackbarHostState.showSnackbar("Produk berhasil diperbarui!")
                                }
                            }
                        )
                    }
                }
                "detail" -> {
                    selectedProduct?.let { product ->
                        ProductDetailScreen(product = product)
                    }
                }
                "profile" -> ProfileScreen(
                    userProfile = viewModel.userProfile,
                    productCount = viewModel.productList.size,
                    onEditClick = { currentScreen = "edit_profile" }
                )
                "edit_profile" -> EditProfileScreen(
                    userProfile = viewModel.userProfile,
                    onSaveProfile = { name, studentClass, email, photoUri ->
                        viewModel.updateUserProfile(name, studentClass, email, photoUri)
                        scope.launch {
                            currentScreen = "profile"
                            snackbarHostState.showSnackbar("Profil berhasil diperbarui!")
                        }
                    }
                )
            }
        }
    }
}