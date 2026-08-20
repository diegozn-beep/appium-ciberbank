package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.tasks.AbrirPerfil;
import edu.pe.cibertec.ciberbank.tasks.CerrarSesion;
import edu.pe.cibertec.ciberbank.tasks.PresionarBotonAtras;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PerfilStepDefinitions {

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Cuando("abre la pantalla de perfil")
    public void abre_la_pantalla_de_perfil() {
        theActorInTheSpotlight().attemptsTo(
                AbrirPerfil.desdeElMenu()
        );
    }

    @Y("pulsa cerrar sesión")
    public void pulsa_cerrar_sesion() {
        theActorInTheSpotlight().attemptsTo(
                CerrarSesion.confirmando()
        );
    }

    @Entonces("debería regresar a la pantalla de login")
    public void deberia_regresar_a_la_pantalla_de_login() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginScreen.BOTON_INGRESAR, isVisible()).forNoMoreThan(15).seconds()
        );
    }

    @Y("presiona el botón atrás del sistema")
    public void presiona_el_boton_atras_del_sistema() {
        theActorInTheSpotlight().attemptsTo(
                PresionarBotonAtras.unaVez()
        );
    }

    @Entonces("debería seguir en la pantalla de login")
    public void deberia_seguir_en_la_pantalla_de_login() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginScreen.BOTON_INGRESAR, isVisible()).forNoMoreThan(20).seconds()
        );
    }
}