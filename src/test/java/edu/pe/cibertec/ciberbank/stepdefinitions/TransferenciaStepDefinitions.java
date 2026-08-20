package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.*;
import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import edu.pe.cibertec.ciberbank.userinterface.ConstanciaScreen;
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.emptyOrNullString;
import static org.hamcrest.Matchers.not;

public class TransferenciaStepDefinitions {

    private static final String CLAVE = "Cibertec123";

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Dado("que Jaime inició sesión con el usuario {string}")
    public void que_jaime_inicio_sesion_con_el_usuario(String usuario) {
        theActorCalled("Jaime").attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre(),
                IniciarSesion.con(usuario, CLAVE)
        );
    }
    @Y("abre la pantalla de transferencia")
    public void abre_la_pantalla_de_transferencia() {
        theActorInTheSpotlight().attemptsTo(
                AbrirTransferencia.desdeElDashboard()
        );
    }

    @Cuando("transfiere {double} al beneficiario {string}")
    public void transfiere_al_beneficiario(double monto, String beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                SeleccionarBeneficiario.llamado(beneficiario),
                Transferir.elMonto(monto)
        );
    }



    @Y("acepta el diálogo de confirmación")
    public void acepta_el_dialogo_de_confirmacion() {
        theActorInTheSpotlight().attemptsTo(
                ResponderEnConfirmacion.confirmando()
        );
    }


    @Entonces("debería ver un número de operación generado")
    public void deberia_ver_un_numero_de_operacion_generado() {
        theActorInTheSpotlight().should(
                seeThat("el número de operación", TextoDe.el(ConstanciaScreen.NUMERO_OPERACION),
                        not(emptyOrNullString()))
        );
    }

    @Y("el saldo debería quedar en {string}")
    public void el_saldo_deberia_quedar_en(String saldo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(TextoDe.el(ConstanciaScreen.SALDO_ACTUALIZADO)).isEqualTo(saldo)
        );
    }

    @Cuando("intenta transferir {double} al beneficiario {string}")
    public void intenta_transferir_al_beneficiario(double monto, String beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                SeleccionarBeneficiario.llamado(beneficiario),
                Transferir.elMonto(monto)
        );
    }

    @Entonces("debería ver el mensaje de error de la transferencia {string}")
    public void deberia_ver_el_mensaje_de_error_de_la_transferencia(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(TextoDe.el(TransferenciaScreen.ERROR_TRANSFERENCIA)).isEqualTo(mensaje)
        );
    }
}