package ec.edu.uagraria.finca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Prueba inicial asociada al integrante indicado por el nombre del archivo.
 * El integrante debe revisarla, comprenderla y publicarla desde su propia cuenta.
 */
class ParcelaTapiaTest {
    @Test
    void convierteDosHectareasEnVeinteMilMetros() {
        Parcela parcela = new Parcela("P-T05", 2.0);
        assertEquals(20000.0, parcela.areaEnMetrosCuadrados(), 0.001);
    }
}
