package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.PerfilScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirPerfil implements Task {

    public static AbrirPerfil desdeElMenu() {
        return new AbrirPerfil();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(DashboardScreen.BOTON_MENU),
                WaitUntil.the(DashboardScreen.BOTON_PERFIL, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DashboardScreen.BOTON_PERFIL),
                WaitUntil.the(PerfilScreen.BOTON_CERRAR_SESION, isVisible()).forNoMoreThan(30).seconds()
        );
    }
}