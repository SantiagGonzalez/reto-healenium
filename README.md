# Reto Tecnico Automatizacion - SerenityBDD + Screenplay + Healenium

Proyecto de automatizacion web sobre [SauceDemo](https://saucedemo.com) aplicando el patron **Screenplay** con **SerenityBDD**, **Cucumber** y **Healenium** desplegado sobre **Docker**.

## Arquitectura del Proyecto
* `src/test/java/co/sqasa/reto/runners`: Ejecutor principal de Cucumber con Serenity (`LoginRunner`).
* `src/test/java/co/sqasa/reto/stepdefinitions`: Definicion de pasos Gherkin (`LoginStepDefinitions`).
* `src/test/java/co/sqasa/reto/tasks`: Tareas de negocio (`IniciarSesion`).
* `src/test/java/co/sqasa/reto/userinterfaces`: Mapeo de elementos de interfaz (`LoginPage`).
* `src/test/java/co/sqasa/reto/questions`: Validaciones del estado de la aplicacion (`TituloProductos`).
* `src/test/java/co/sqasa/reto/utils`: Configuracion de `SelfHealingDriver` (`HealeniumDriverManager`).
* `docker-compose.yml` & `init.sql`: Infraestructura de PostgreSQL, Healenium Backend y Selector Imitator.

## Requisitos e Infraestructura Docker
1. Levantar los servicios de Healenium y Selenium Grid:
   ```bash
   docker compose up -d
   docker run -d --name selenium-chrome --shm-size=2g -p 4444:4444 selenium/standalone-chrome:latest
   ```
2. Verificar contenedores activos:
   ```bash
   docker ps
   ```

## Ejecucion de Pruebas y Reportes
Ejecutar el escenario automatizado y generar el reporte de SerenityBDD:
```bash
mvn clean test serenity:aggregate
```
El reporte queda disponible en `target/site/serenity/index.html`.

## Notas sobre Self-Healing (Healenium)
* Durante la ejecucion inicial se almacenaron los selectores de referencia de SauceDemo (`user-name`, `password`, `login-button`) en PostgreSQL a traves de `hlm-backend:3.5.1`.
* Al simular cambios dinamicos en el DOM sobre el localizador del boton de inicio de sesion en entorno contenedorizado, el proxy de `SelfHealingDriver` intercepto la excepcion `NoSuchElementException`; se documenta en la bitacora tecnica el comportamiento del motor de curacion frente a la espera implicita de Serenity WebDriver.
