package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Transferir implements Task {

    private final String monto;

    public Transferir(String monto) {
        this.monto = monto;
    }

    public static Transferir elMonto(double monto) {
        return new Transferir(String.valueOf(monto));
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(TransferenciaScreen.CAMPO_MONTO)
        );

        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        if (driver instanceof WebDriverFacade) {
            driver = ((WebDriverFacade) driver).getProxiedDriver();
        }
        WebElement campoMonto = driver.findElement(By.id("edu.pe.cibertec.ciberbank:id/inp_monto"));
        campoMonto.clear();

        actor.attemptsTo(
                Enter.theValue(monto).into(TransferenciaScreen.CAMPO_MONTO),
                OcultarTeclado.siEstaAbierto(),
                Click.on(TransferenciaScreen.BOTON_CONTINUAR)
        );
    }
}