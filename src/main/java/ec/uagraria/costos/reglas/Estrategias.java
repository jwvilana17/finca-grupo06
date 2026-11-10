
package ec.uagraria.costos.reglas;

import ec.uagraria.costos.dominio.Insumo;

public final class Estrategias {

    // Valor referencial de un jornal en dólares.
    public static final double VALOR_JORNAL = 18.50;

    // Porcentaje de IVA utilizado en el taller.
    public static final double IVA = 0.15;

    // Evita crear objetos de esta clase.
    private Estrategias() {
    }

    // Estrategia 1: costo directo de los insumos.
    public static EstrategiaCosto costoDirecto() {
        return lote -> lote.costoInsumos();
    }

    // Estrategia 2: insumos más mano de obra.
    public static EstrategiaCosto costoConManoDeObra() {
        return lote -> lote.costoInsumos()
                + lote.jornalesPorHectarea()
                * lote.hectareas()
                * VALOR_JORNAL;
    }

    // Estrategia 3: costo de producción por hectárea.
    public static EstrategiaCosto costoPorHectarea() {
        return lote -> costoConManoDeObra()
                .calcular(lote) / lote.hectareas();
    }

    // Estrategia 4: subsidio aplicado a la urea.
    public static EstrategiaCosto costoConSubsidioFertilizante(
            double porcentaje) {

        return lote -> {
            double descuento = lote.insumos().stream()
                    .filter(i -> i.nombre()
                            .toLowerCase().contains("urea"))
                    .mapToDouble(Insumo::costo)
                    .sum() * porcentaje;

            return costoConManoDeObra()
                    .calcular(lote) - descuento;
        };
    }

    // Estrategia 5: agregar IVA a otra estrategia.
    public static EstrategiaCosto conIva(
            EstrategiaCosto base) {

        return lote -> base.calcular(lote) * (1 + IVA);
    }
}
