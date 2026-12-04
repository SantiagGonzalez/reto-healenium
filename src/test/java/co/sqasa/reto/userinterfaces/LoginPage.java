package co.sqasa.reto.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {
    public static final Target TXT_USERNAME = Target.the("campo de usuario").located(By.id("user-name"));
    public static final Target TXT_PASSWORD = Target.the("campo de contrasena").located(By.id("password"));
    public static final Target BTN_LOGIN = Target.the("boton de iniciar sesion").located(By.id("login-button"));
    public static final Target LBL_PRODUCTS_TITLE = Target.the("titulo de la pagina de productos").located(By.cssSelector("span.title"));
}
