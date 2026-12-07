
package ec.edu.uagraria.finca.servicio;

/**
 * Taller 7: representa un elemento del inventario GanaTrack.
 */
public record ItemInventario(
        String codigo,
        String tipo,
        String descripcion,
        double cantidad
) {

    public ItemInventario {
        if (cantidad < 0) {
            throw new IllegalArgumentException(
                    "La cantidad no puede ser negativa"
            );
        }
    }
}
