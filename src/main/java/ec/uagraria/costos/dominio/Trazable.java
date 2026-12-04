
package ec.uagraria.costos.dominio;

import java.util.UUID;

public final class Trazable {

    private Trazable() {
    }

    public static String generarCodigo(String prefijo) {
        return prefijo + "-" +
                UUID.randomUUID().toString()
                        .substring(0, 8)
                        .toUpperCase();
    }
}
