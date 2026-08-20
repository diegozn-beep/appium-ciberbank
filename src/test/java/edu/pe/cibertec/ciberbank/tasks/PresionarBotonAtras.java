package edu.pe.cibertec.ciberbank.tasks;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebDriver;

public class PresionarBotonAtras implements Task {

    private static final String APP_PACKAGE = "edu.pe.cibertec.ciberbank";

    public static PresionarBotonAtras unaVez() {
        return new PresionarBotonAtras();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        if (driver instanceof WebDriverFacade) {
            driver = ((WebDriverFacade) driver).getProxiedDriver();
        }
        if (driver instanceof AndroidDriver) {
            AndroidDriver androidDriver = (AndroidDriver) driver;
            androidDriver.pressKey(new KeyEvent(AndroidKey.BACK));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException interrupcion) {
                Thread.currentThread().interrupt();
            }
            androidDriver.activateApp(APP_PACKAGE);
        }
    }
}