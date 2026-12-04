package co.sqasa.reto.tasks;
import co.sqasa.reto.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import static net.serenitybdd.screenplay.Tasks.instrumented;
public class IniciarSesion implements Task {
 private final String u, c;
 public IniciarSesion(String u, String c){this.u=u;this.c=c;}
 public static IniciarSesion conCredenciales(String u, String c){return instrumented(IniciarSesion.class,u,c);}
 public <T extends Actor> void performAs(T a){a.attemptsTo(Enter.theValue(u).into(LoginPage.TXT_USERNAME),Enter.theValue(c).into(LoginPage.TXT_PASSWORD),Click.on(LoginPage.BTN_LOGIN));}
}
