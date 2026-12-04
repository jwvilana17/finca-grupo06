
package ec.uagraria.costos.reglas;

import ec.uagraria.costos.dominio.Lote;

@FunctionalInterface
public interface EstrategiaCosto {

    // Método que calcula el costo de un lote.
    double calcular(Lote lote);

    // Descripción predeterminada de la estrategia.
    default String descripcion() {
        return "Estrategia de costo";
    }
}
