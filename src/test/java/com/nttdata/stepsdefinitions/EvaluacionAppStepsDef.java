package com.nttdata.stepsdefinitions;

import com.nttdata.steps.CartSteps;
import com.nttdata.steps.ProductDetailSteps;
import com.nttdata.steps.ProductsSteps;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

public class EvaluacionAppStepsDef {

    @Steps
    ProductsSteps productsSteps;

    @Steps
    ProductDetailSteps productDetailSteps;

    @Steps
    CartSteps cartSteps;

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaAplicacionDeSauceLabs() {
        productsSteps.validarCargaProductos();
    }

    @Given("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        productsSteps.validarCargaProductos();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregoUnidadesDelSiguienteProducto(int unidades, String producto) {
        productsSteps.seleccionarProducto(producto);
        productDetailSteps.agregarAlCarrito(unidades);
    }

    @Then("valido el carrito de compra actualice correctamente {int}")
    public void validoElCarritoDeCompraActualiceCorrectamente(int unidadesEsperadas) {
        productDetailSteps.navegarAlCarrito();
        cartSteps.validarCantidadItems(unidadesEsperadas);
    }
}