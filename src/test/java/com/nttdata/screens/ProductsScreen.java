package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductsScreen extends PageObject {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement lblTituloProductos;

    public boolean isProductDisplayed(){
        waitFor(ExpectedConditions.visibilityOf(lblTituloProductos));
        return lblTituloProductos.isDisplayed();
    }

    public void clickProducto(String nombreProducto){
        String xpath = "//android.widget.ImageView[@resource-id='com.saucelabs.mydemoapp.android:id/productIV' and @content-desc='%s']";
        String fullXpath = String.format(xpath, nombreProducto);

        WebElement producto = getDriver().findElement(By.xpath(fullXpath));
        waitFor(ExpectedConditions.elementToBeClickable(producto));
        producto.click();
    }
}