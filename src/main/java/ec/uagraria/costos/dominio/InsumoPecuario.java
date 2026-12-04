
package ec.uagraria.costos.dominio;

public record InsumoPecuario(
        String codigo,
        String nombre,
        int cantidad,
        double precioUnitario
) {
    public InsumoPecuario {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException(
                    "El codigo es obligatorio"
            );
        }

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre es obligatorio"
            );
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor a cero"
            );
        }

        if (precioUnitario < 0) {
            throw new IllegalArgumentException(
                    "El precio no puede ser negativo"
            );
        }
    }

    public double calcularCostoTotal() {
        return cantidad * precioUnitario;
    }
}
