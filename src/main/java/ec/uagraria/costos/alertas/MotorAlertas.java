
package ec.uagraria.costos.alertas;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MotorAlertas {

    private final List<ReglaAlerta> reglas =
            new ArrayList<>();

    private final List<ObservadorAlertas> observadores =
            new ArrayList<>();

    public void agregarRegla(ReglaAlerta regla) {
        reglas.add(regla);
    }

    public void suscribir(ObservadorAlertas observador) {
        observadores.add(observador);
    }

    public int procesar(DatosGanaderos datos) {

        int publicadas = 0;

        for (ReglaAlerta regla : reglas) {

            Optional<Alerta> resultado =
                    regla.evaluar(datos);

            if (resultado.isPresent()) {

                Alerta alerta = resultado.get();

                for (ObservadorAlertas observador
                        : observadores) {

                    observador.notificar(alerta);
                }

                publicadas++;
            }
        }

        return publicadas;
    }
}
