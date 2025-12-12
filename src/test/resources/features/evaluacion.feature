Feature: Carrito de compras
  Como usuario de la aplicación SauceLabs
  Quiero seleccionar productos y añadirlos al carrito
  Para verificar que el contador del carrito funciona correctamente

  @TestEvaluacion
  Scenario Outline: Validar la funcionalidad del carrito de compras
    Given estoy en la aplicación de SauceLabs
    And valido que carguen correctamente los productos en la galeria
    When agrego <UNIDADES> del siguiente producto "<PRODUCTO>"
    Then valido el carrito de compra actualice correctamente <UNIDADES>

    Examples:
      | PRODUCTO                  | UNIDADES |
      | Sauce Labs Backpack       | 1        |
      | Sauce Labs Bolt T-Shirt   | 1        |
      | Sauce Labs Bike Light     | 2        |