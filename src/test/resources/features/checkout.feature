@checkout
Feature: Proceso de compra

  Background:
    Given que el usuario esta logueado en la aplicacion

  Scenario: Completar compra exitosamente
    Given que el usuario tiene productos en el carrito
    When procede al checkout
    And ingresa los datos de envio:
      | nombre   | apellido | zip   |
      | Juan     | Perez    | 12345 |
    And confirma la compra
    Then deberia ver el mensaje de compra exitosa

  Scenario: Carrito vacio no permite checkout
    Given que el usuario tiene el carrito vacio
    When intenta proceder al checkout
    Then deberia ver mensaje de carrito vacio

  Scenario: Validar que no se puede completar compra sin direccion
    Given que el usuario tiene productos en el carrito
    When procede al checkout
    And intenta continuar sin ingresar datos
    Then deberia ver el mensaje de error "First Name is required"