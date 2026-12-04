
package ec.uagraria.costos.alertas;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

public final class ReglasGanaderas {

    private ReglasGanaderas() {
    }

    // REGLA 1: VACUNA VENCIDA
    public static ReglaAlerta vacunaVencida() {
        return vacunaVencida(Clock.systemDefaultZone());
    }

    public static ReglaAlerta vacunaVencida(Clock reloj) {
        return datos -> {

            LocalDate hoy = LocalDate.now(reloj);

            if (datos.fechaVencimientoVacuna().isBefore(hoy)) {
                return Optional.of(new Alerta(
                        TipoAlerta.VACUNA_VENCIDA,
                        datos.codigo(),
                        "La vacuna del bovino esta vencida",
                        LocalDateTime.now(reloj)
                ));
            }

            return Optional.empty();
        };
    }

    // REGLA 2: CAIDA DE PRODUCCION
    public static ReglaAlerta caidaProduccion() {
        return datos -> {

            double anterior = datos.produccionAnterior();
            double actual = datos.produccionActual();

            if (anterior <= 0) {
                return Optional.empty();
            }

            double porcentajeCaida =
                    ((anterior - actual) / anterior) * 100.0;

            double umbral = ConfiguracionGanadera.INSTANCIA
                    .getPorcentajeCaidaProduccion();

            if (porcentajeCaida > umbral) {
                return Optional.of(new Alerta(
                        TipoAlerta.CAIDA_PRODUCCION,
                        datos.codigo(),
                        "La produccion disminuyo un "
                                + porcentajeCaida + "%",
                        LocalDateTime.now()
                ));
            }

            return Optional.empty();
        };
    }

    // REGLA 3: DESPACHO RETENIDO
    public static ReglaAlerta despachoRetenido() {
        return datos -> {

            int dias = datos.diasDespachoRetenido();

            int limite = ConfiguracionGanadera.INSTANCIA
                    .getDiasMaximosDespachoRetenido();

            if (dias > limite) {
                return Optional.of(new Alerta(
                        TipoAlerta.DESPACHO_RETENIDO,
                        datos.codigo(),
                        "El despacho lleva "
                                + dias + " dias retenido",
                        LocalDateTime.now()
                ));
            }

            return Optional.empty();
        };
    }
}
