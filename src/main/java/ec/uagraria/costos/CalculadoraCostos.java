

package ec.uagraria.costos;

import ec.uagraria.costos.dominio.Lote;
import ec.uagraria.costos.reglas.EstrategiaCosto;

import java.util.Optional;

public class CalculadoraCostos {

    // Estrategia utilizada para calcular los costos.
    private EstrategiaCosto estrategia;

    // Constructor sin estrategia inicial.
    public CalculadoraCostos() {
    }

    // Constructor con una estrategia definida.
    public CalculadoraCostos(EstrategiaCosto estrategia) {
        this.estrategia = estrategia;
    }

    // Permite cambiar la estrategia de cálculo.
    public void setEstrategia(EstrategiaCosto estrategia) {
        this.estrategia = estrategia;
    }

    // Calcula el costo del lote usando Optional.
    public Optional<Double> calcular(Lote lote) {
        if (estrategia == null || lote == null) {
            return Optional.empty();
        }

        return Optional.of(estrategia.calcular(lote));
    }

    // Redondea el resultado a dos decimales.
    public static double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
