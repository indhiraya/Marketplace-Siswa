package com.example.marketplace.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.marketplace.model.Product
import com.example.marketplace.model.UserProfile

class MarketViewModel : ViewModel() {
    val productList = mutableStateListOf<Product>()

    var userProfile by mutableStateOf(UserProfile())
        private set

    init {
        productList.add(Product(name = "Brownies Lumer", price = "15000", description = "Cokelat melimpah."))
        productList.add(Product(name = "Kaos Custom", price = "85000", description = "Bahan adem."))
    }

    fun addProduct(product: Product) {
        productList.add(0, product)
    }

    fun removeProduct(product: Product) {
        productList.remove(product)
    }

    fun updateProduct(updatedProduct: Product) {
        val index = productList.indexOfFirst { it.id == updatedProduct.id }
        if (index != -1) {
            productList[index] = updatedProduct
        }
    }

    fun updateUserProfile(newName: String, newClass: String, newEmail: String, newPhotoUri: String?) {
        userProfile = userProfile.copy(
            name = newName,
            studentClass = newClass,
            email = newEmail,
            photoUri = newPhotoUri
        )
    }
}