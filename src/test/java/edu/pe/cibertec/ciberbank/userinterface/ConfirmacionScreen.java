package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ConfirmacionScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private ConfirmacionScreen() {
    }

    public static final Target BOTON_CONFIRMAR =
            Target.the("botón Aceptar del diálogo").located(By.id("android:id/button1"));

    public static final Target BOTON_VOLVER =
            Target.the("botón Cancelar del diálogo").located(By.id("android:id/button2"));

    public static final Target RESUMEN_DESTINO =
            Target.the("beneficiario del resumen").located(By.id(PAQUETE + "lbl_resumen_destino"));

    public static final Target RESUMEN_MONTO =
            Target.the("monto del resumen").located(By.id(PAQUETE + "lbl_resumen_monto"));
}