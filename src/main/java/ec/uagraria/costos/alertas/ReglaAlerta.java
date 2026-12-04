
package ec.uagraria.costos.alertas;

import java.util.Optional;

@FunctionalInterface
public interface ReglaAlerta {

    Optional<Alerta> evaluar(DatosGanaderos datos);

}
