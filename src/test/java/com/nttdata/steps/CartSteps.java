package com.nttdata.steps;

import com.nttdata.screens.CartScreen;
import org.junit.Assert;

public class CartSteps {

    CartScreen cartScreen;

    public void validarCantidadItems(int cantidadEsperada){
        int cantidadReal = cartScreen.obtenerCantidadCarrito();
        Assert.assertEquals("La cantidad en el carrito no coincide", cantidadEsperada, cantidadReal);
    }
}