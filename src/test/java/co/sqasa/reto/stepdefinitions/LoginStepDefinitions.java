package co.sqasa.reto.stepdefinitions;

import co.sqasa.reto.questions.TituloProductos;
import co.sqasa.reto.tasks.IniciarSesion;
import co.sqasa.reto.utils.HealeniumDriverManager;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class LoginStepDefinitions {
    private Actor usuario;

    @Before
    public void prepararEscenario() {
        usuario = Actor.named("Analista QA");
        usuario.can(BrowseTheWeb.with(HealeniumDriverManager.getDriver()));
    }

    @Given("que el usuario abre la pagina de SauceDemo")
    public void abrirSauceDemo() {
        usuario.attemptsTo(Open.url("https://saucedemo.com"));
    }

    @When("ingresa las credenciales {string} y {string}")
    public void ingresarCredenciales(String user, String pass) {
        usuario.attemptsTo(IniciarSesion.conCredenciales(user, pass));
    }

    @Then("deberia ver el catalogo de productos con el titulo {string}")
    public void verificarTitulo(String tituloEsperado) {
        usuario.should(seeThat(TituloProductos.esVisible(), equalTo(tituloEsperado)));
    }
}
