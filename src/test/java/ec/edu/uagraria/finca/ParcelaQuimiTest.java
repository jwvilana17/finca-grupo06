package ec.edu.uagraria.finca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Prueba inicial asociada al integrante indicado por el nombre del archivo.
 * El integrante debe revisarla, comprenderla y publicarla desde su propia cuenta.
 */
class ParcelaQuimiTest {
    @Test
    void convierteCuartoDeHectareaEnDosMilQuinientosMetros() {
        Parcela parcela = new Parcela("P-Q03", 0.25);
        assertEquals(2500.0, parcela.areaEnMetrosCuadrados(), 0.001);
    }
}
