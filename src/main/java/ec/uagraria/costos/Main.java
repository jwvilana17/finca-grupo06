
package ec.uagraria.costos;

import ec.uagraria.costos.dominio.Banano;
import ec.uagraria.costos.dominio.Cacao;
import ec.uagraria.costos.dominio.Insumo;
import ec.uagraria.costos.dominio.Lote;
import ec.uagraria.costos.reglas.Estrategias;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Lote de banano utilizado en la guía del taller.
        Lote lote = new Lote(
                "L-01",
                new Banano("Cavendish"),
                4.0,
                List.of(
                        new Insumo("Urea 50 kg", 12, "saco", 32.50),
                        new Insumo("Fungicida", 8, "litro", 21.75),
                        new Insumo("Semilla certificada", 1, "lote", 180.00)
                )
        );

        CalculadoraCostos calculadora = new CalculadoraCostos();

        // Prueba sin estrategia configurada.
        System.out.println("Sin estrategia: "
                + calculadora.calcular(lote));

        // Estrategia 1: costo directo.
        calculadora.setEstrategia(Estrategias.costoDirecto());
        mostrarResultado("Costo directo", calculadora, lote);

        // Estrategia 2: costo con mano de obra.
        calculadora.setEstrategia(Estrategias.costoConManoDeObra());
        mostrarResultado("Insumos + mano de obra", calculadora, lote);

        // Estrategia 3: costo por hectárea.
        calculadora.setEstrategia(Estrategias.costoPorHectarea());
        mostrarResultado("Costo por hectárea", calculadora, lote);

        // Estrategia 4: subsidio del 20 % a la urea.
        calculadora.setEstrategia(
                Estrategias.costoConSubsidioFertilizante(0.20)
        );
        mostrarResultado("Con subsidio del 20 %", calculadora, lote);

        // Estrategia 5: costo con IVA del 15 %.
        calculadora.setEstrategia(
                Estrategias.conIva(Estrategias.costoConManoDeObra())
        );
        mostrarResultado("Con IVA del 15 %", calculadora, lote);

        // Lote adicional de cacao orgánico.
        Lote cacao = new Lote(
                "L-02",
                new Cacao("Nacional", true),
                2.5,
                List.of(
                        new Insumo("Urea 50 kg", 5, "saco", 32.50),
                        new Insumo("Abono orgánico", 30, "saco", 9.80)
                )
        );

        System.out.println("Jornales por hectárea de cacao: "
                + cacao.jornalesPorHectarea());

        calculadora.setEstrategia(Estrategias.costoConManoDeObra());
        mostrarResultado("Costo cacao orgánico", calculadora, cacao);
    }

    private static void mostrarResultado(
            String nombre,
            CalculadoraCostos calculadora,
            Lote lote) {

        double resultado = calculadora.calcular(lote)
                .orElseThrow();

        System.out.printf("%s: USD %.2f%n",
                nombre,
                CalculadoraCostos.redondear(resultado));
    }
}
