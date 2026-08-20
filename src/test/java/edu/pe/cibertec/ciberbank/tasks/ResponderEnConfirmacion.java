package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ResponderEnConfirmacion implements Task {

    private final Target boton;

    public ResponderEnConfirmacion(Target boton) {
        this.boton = boton;
    }

    public static ResponderEnConfirmacion confirmando() {
        return new ResponderEnConfirmacion(ConfirmacionScreen.BOTON_CONFIRMAR);
    }

    public static ResponderEnConfirmacion volviendo() {
        return new ResponderEnConfirmacion(ConfirmacionScreen.BOTON_VOLVER);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(boton, isVisible()).forNoMoreThan(20).seconds(),
                Click.on(boton)
        );
    }
}