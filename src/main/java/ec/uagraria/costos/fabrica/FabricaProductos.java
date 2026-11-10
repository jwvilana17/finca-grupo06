
package ec.uagraria.costos.fabrica;

import ec.uagraria.costos.dominio.Bovino;
import ec.uagraria.costos.dominio.InsumoPecuario;
import ec.uagraria.costos.dominio.PastoForraje;
import ec.uagraria.costos.dominio.Trazable;

public final class FabricaProductos {

    private FabricaProductos() {
    }

    public static Object crear(
            TipoProducto tipo,
            String nombre,
            double valor,
            double datoAdicional
    ) {
        return switch (tipo) {

            case PASTO_FORRAJE -> new PastoForraje(
                    Trazable.generarCodigo("PAS"),
                    nombre,
                    valor
            );

            case BOVINO -> new Bovino(
                    Trazable.generarCodigo("BOV"),
                    nombre,
                    "Mestizo",
                    valor
            );

            case INSUMO_PECUARIO -> new InsumoPecuario(
                    Trazable.generarCodigo("INS"),
                    nombre,
                    (int) valor,
                    datoAdicional
            );
        };
    }
}
