
package ec.uagraria.costos.dominio;

public record Insumo(
        String nombre,
        double cantidad,
        String unidad,
        double precioUnitario
) {
    // Valida los valores antes de crear el insumo.
    public Insumo {
        if (cantidad < 0 || precioUnitario < 0) {
            throw new IllegalArgumentException(
                    "Cantidad y precio deben ser mayores o iguales a cero");
        }
    }

    // Calcula el costo total del insumo.
    public double costo() {
        return cantidad * precioUnitario;
    }
}
