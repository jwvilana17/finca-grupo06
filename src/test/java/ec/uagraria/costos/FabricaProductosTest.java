
package ec.uagraria.costos;

import ec.uagraria.costos.dominio.Bovino;
import ec.uagraria.costos.dominio.InsumoPecuario;
import ec.uagraria.costos.dominio.PastoForraje;
import ec.uagraria.costos.fabrica.FabricaProductos;
import ec.uagraria.costos.fabrica.TipoProducto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FabricaProductosTest {

    @Test
    void crearPastoForraje() {

        Object producto = FabricaProductos.crear(
                TipoProducto.PASTO_FORRAJE,
                "Pasto Brachiaria",
                5.0,
                0.0
        );

        assertInstanceOf(PastoForraje.class, producto);

        PastoForraje pasto = (PastoForraje) producto;

        assertEquals("Pasto Brachiaria", pasto.nombre());
        assertEquals(5.0, pasto.hectareas());
        assertTrue(pasto.codigo().startsWith("PAS-"));
    }

    @Test
    void crearBovino() {

        Object producto = FabricaProductos.crear(
                TipoProducto.BOVINO,
                "BOV-001",
                450.0,
                0.0
        );

        assertInstanceOf(Bovino.class, producto);

        Bovino bovino = (Bovino) producto;

        assertEquals("BOV-001", bovino.identificacion());
        assertEquals(450.0, bovino.pesoKg());
        assertTrue(bovino.codigo().startsWith("BOV-"));
    }

    @Test
    void crearInsumoPecuario() {

        Object producto = FabricaProductos.crear(
                TipoProducto.INSUMO_PECUARIO,
                "Vacuna bovina",
                10,
                8.50
        );

        assertInstanceOf(InsumoPecuario.class, producto);

        InsumoPecuario insumo = (InsumoPecuario) producto;

        assertEquals("Vacuna bovina", insumo.nombre());
        assertEquals(10, insumo.cantidad());
        assertEquals(85.0, insumo.calcularCostoTotal());
        assertTrue(insumo.codigo().startsWith("INS-"));
    }
}
