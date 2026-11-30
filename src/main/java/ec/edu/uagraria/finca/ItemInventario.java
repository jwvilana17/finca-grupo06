package ec.edu.uagraria.finca;

public class ItemInventario {

package ec.edu.uagraria.finca.servicio;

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
}

