
package ec.uagraria.costos.alertas;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SistemaAlertasGanaderas {

    public static void main(String[] args) {

        // Crear el motor de alertas
        MotorAlertas motor = new MotorAlertas();

        // Registrar las tres reglas de GanaTrack
        motor.agregarRegla(ReglasGanaderas.vacunaVencida());
        motor.agregarRegla(ReglasGanaderas.caidaProduccion());
        motor.agregarRegla(ReglasGanaderas.despachoRetenido());

        // Observador 1: notificaciones en consola
        motor.suscribir(alerta ->
                System.out.println(
                        "ALERTA [" + alerta.tipo() + "] "
                                + alerta.codigo() + ": "
                                + alerta.mensaje()
                )
        );

        // Observador 2: bitacora en memoria
        List<Alerta> bitacora = new ArrayList<>();
        motor.suscribir(bitacora::add);

        // Datos de ejemplo para evaluar las alertas
        DatosGanaderos datos = new DatosGanaderos(
                "BOV-001",
                LocalDate.now().minusDays(5),
                100.0,
                70.0,
                5
        );

        // Ejecutar el motor
        int total = motor.procesar(datos);

        System.out.println("----------------------");
        System.out.println("Total de alertas: " + total);
        System.out.println(
                "Alertas en bitacora: " + bitacora.size()
        );
    }
}
