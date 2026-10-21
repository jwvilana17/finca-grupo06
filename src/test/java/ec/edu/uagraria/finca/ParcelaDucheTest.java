package ec.edu.uagraria.finca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Prueba inicial asociada al integrante indicado por el nombre del archivo.
 * El integrante debe revisarla, comprenderla y publicarla desde su propia cuenta.
 */
class ParcelaDucheTest {
    @Test
    void convierteTresHectareasEnTreintaMilMetros() {
        Parcela parcela = new Parcela("P-D02", 3.0);
        assertEquals(30000.0, parcela.areaEnMetrosCuadrados(), 0.001);
    }
}
