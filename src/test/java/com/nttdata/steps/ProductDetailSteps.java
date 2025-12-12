package com.nttdata.steps;

import com.nttdata.screens.ProductDetailScreen;

public class ProductDetailSteps {

    ProductDetailScreen productDetailScreen;

    public void agregarAlCarrito(int cantidad){
        for (int i = 1; i < cantidad; i++) {
            productDetailScreen.clickAumentarCantidad();
        }
        productDetailScreen.clickAddTocar();
    }

    public void navegarAlCarrito(){
        productDetailScreen.clickIconoCarrito();
    }
}