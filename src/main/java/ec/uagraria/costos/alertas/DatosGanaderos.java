
package ec.uagraria.costos.alertas;

import java.time.LocalDate;

public record DatosGanaderos(
        String codigo,
        LocalDate fechaVencimientoVacuna,
        double produccionAnterior,
        double produccionActual,
        int diasDespachoRetenido
) {
    public DatosGanaderos {

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException(
                    "El codigo es obligatorio"
            );
        }

        if (fechaVencimientoVacuna == null) {
            throw new IllegalArgumentException(
                    "La fecha de vacuna es obligatoria"
            );
        }

        if (produccionAnterior < 0 ||
                produccionActual < 0) {
            throw new IllegalArgumentException(
                    "La produccion no puede ser negativa"
            );
        }

        if (diasDespachoRetenido < 0) {
            throw new IllegalArgumentException(
                    "Los dias de retencion no pueden ser negativos"
            );
        }
    }
}
