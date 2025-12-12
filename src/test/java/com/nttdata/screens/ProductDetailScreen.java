package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductDetailScreen extends PageObject {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement btnAddToCart;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/plusIV")
    private WebElement btnAumentarCantidad;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartRL")
    private WebElement iconoCarrito;

    public void clickAddTocar(){
        waitFor(ExpectedConditions.visibilityOf(btnAddToCart));
        btnAddToCart.click();
    }

    public void clickAumentarCantidad(){
        waitFor(ExpectedConditions.visibilityOf(btnAumentarCantidad));
        btnAumentarCantidad.click();
    }

    public void clickIconoCarrito(){
        waitFor(ExpectedConditions.visibilityOf(iconoCarrito));
        iconoCarrito.click();
    }
}