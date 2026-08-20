package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;
import io.appium.java_client.AppiumDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.questions.Text;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class DesplazarLista implements Task {

    private static final int INTENTOS_MAXIMOS = 10;

    public static DesplazarLista hastaElFinal() {
        return new DesplazarLista();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        if (driver instanceof WebDriverFacade) {
            driver = ((WebDriverFacade) driver).getProxiedDriver();
        }
        if (!(driver instanceof AppiumDriver)) {
            return;
        }
        AppiumDriver appiumDriver = (AppiumDriver) driver;

        String contadorAnterior = "";
        for (int intento = 0; intento < INTENTOS_MAXIMOS; intento++) {
            swipeHaciaArriba(appiumDriver);

            String contadorActual = actor.asksFor(Text.of(MovimientosScreen.CONTADOR_MOVIMIENTOS));
            if (contadorActual.equals(contadorAnterior)) {
                break;
            }
            contadorAnterior = contadorActual;
        }
    }

    private void swipeHaciaArriba(AppiumDriver driver) {
        Dimension pantalla = driver.manage().window().getSize();
        int centroX = pantalla.getWidth() / 2;
        int puntoInicioY = (int) (pantalla.getHeight() * 0.80);
        int puntoFinY = (int) (pantalla.getHeight() * 0.25);

        PointerInput dedo = new PointerInput(PointerInput.Kind.TOUCH, "dedo");
        Sequence swipe = new Sequence(dedo, 0);
        swipe.addAction(dedo.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), new Point(centroX, puntoInicioY)));
        swipe.addAction(dedo.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(new Pause(dedo, Duration.ofMillis(150)));
        swipe.addAction(dedo.createPointerMove(Duration.ofMillis(400),
                PointerInput.Origin.viewport(), new Point(centroX, puntoFinY)));
        swipe.addAction(dedo.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        List<Sequence> gestos = Collections.singletonList(swipe);
        driver.perform(gestos);
    }
}