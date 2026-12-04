package co.sqasa.reto.utils;

import com.epam.healenium.SelfHealingDriver;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebDriver;

public class HealeniumDriverManager {
    private static SelfHealingDriver healingDriver;

    public static WebDriver getDriver() {
        WebDriver original = ThucydidesWebDriverSupport.getDriver();
        if (original instanceof WebDriverFacade) {
            original = ((WebDriverFacade) original).getProxiedDriver();
        }
        if (healingDriver == null || healingDriver.getDelegate() != original) {
            healingDriver = SelfHealingDriver.create(original);
        }
        return healingDriver;
    }
}
