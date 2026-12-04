
package ec.uagraria.costos.alertas;

import java.time.LocalDateTime;

public record Alerta(
        TipoAlerta tipo,
        String codigo,
        String mensaje,
        LocalDateTime fechaHora
) {

    public Alerta {
        if (tipo == null) {
            throw new IllegalArgumentException(
                    "El tipo de alerta es obligatorio"
            );
        }

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException(
                    "El codigo es obligatorio"
            );
        }

        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException(
                    "El mensaje es obligatorio"
            );
        }

        if (fechaHora == null) {
            throw new IllegalArgumentException(
                    "La fecha y hora son obligatorias"
            );
        }
    }
}
