Feature: Autenticacion en SauceDemo con Self-Healing

  Scenario: Inicio de sesion exitoso con usuario estandar
    Given que el usuario abre la pagina de SauceDemo
    When ingresa las credenciales "standard_user" y "secret_sauce"
    Then deberia ver el catalogo de productos con el titulo "Products"
