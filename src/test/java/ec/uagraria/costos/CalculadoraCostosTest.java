
package ec.uagraria.costos;

import ec.uagraria.costos.dominio.Banano;
import ec.uagraria.costos.dominio.Insumo;
import ec.uagraria.costos.dominio.Lote;
import ec.uagraria.costos.reglas.Estrategias;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraCostosTest {

    private Lote loteBanano() {
        return new Lote(
                "L-01",
                new Banano("Cavendish"),
                4.0,
                List.of(
                        new Insumo("Urea 50 kg", 12, "saco", 32.50),
                        new Insumo("Fungicida", 8, "litro", 21.75),
                        new Insumo("Semilla certificada", 1, "lote", 180.00)
                )
        );
    }

    @Test
    void sinEstrategiaDevuelveOptionalVacio() {
        CalculadoraCostos calc = new CalculadoraCostos();

        assertTrue(calc.calcular(loteBanano()).isEmpty());
    }

    @Test
    void costoDirecto() {
        CalculadoraCostos calc =
                new CalculadoraCostos(Estrategias.costoDirecto());

        assertEquals(744.00,
                calc.calcular(loteBanano()).orElseThrow(), 0.01);
    }

    @Test
    void costoConManoDeObra() {
        CalculadoraCostos calc =
                new CalculadoraCostos(Estrategias.costoConManoDeObra());

        assertEquals(2076.00,
                calc.calcular(loteBanano()).orElseThrow(), 0.01);
    }

    @Test
    void costoPorHectarea() {
        CalculadoraCostos calc =
                new CalculadoraCostos(Estrategias.costoPorHectarea());

        assertEquals(519.00,
                calc.calcular(loteBanano()).orElseThrow(), 0.01);
    }

    @Test
    void costoConSubsidio() {
        CalculadoraCostos calc = new CalculadoraCostos(
                Estrategias.costoConSubsidioFertilizante(0.20));

        assertEquals(1998.00,
                calc.calcular(loteBanano()).orElseThrow(), 0.01);
    }

    @Test
    void costoConIVA() {
        CalculadoraCostos calc = new CalculadoraCostos(
                Estrategias.conIva(Estrategias.costoConManoDeObra()));

        assertEquals(2387.40,
                calc.calcular(loteBanano()).orElseThrow(), 0.01);
    }
}
