package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartScreen extends PageObject {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement lblTituloCarrito;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/itemsTV")
    private WebElement txtTotalItems;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement btnCheckout;

    public int obtenerCantidadCarrito(){
        waitFor(ExpectedConditions.visibilityOf(lblTituloCarrito));

        waitFor(ExpectedConditions.visibilityOf(txtTotalItems));

        String texto = txtTotalItems.getText().replace(" Items", "").replace(" Item", "").trim();
        return Integer.parseInt(texto);
    }
}