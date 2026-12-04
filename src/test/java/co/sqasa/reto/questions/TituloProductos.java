package co.sqasa.reto.questions;

import co.sqasa.reto.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class TituloProductos implements Question<String> {
    public static TituloProductos esVisible() {
        return new TituloProductos();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(LoginPage.LBL_PRODUCTS_TITLE).answeredBy(actor);
    }
}
