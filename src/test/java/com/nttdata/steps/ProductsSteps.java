package com.nttdata.steps;

import com.nttdata.screens.ProductsScreen;
import org.junit.Assert;

public class ProductsSteps {

    ProductsScreen productsScreen;

    public void validarCargaProductos(){
        Assert.assertTrue("No se mostró el título de productos", productsScreen.isProductDisplayed());
    }

    public void seleccionarProducto(String nombreProducto){
        productsScreen.clickProducto(nombreProducto);
    }
}