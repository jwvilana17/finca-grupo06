
package ec.uagraria.costos.dominio;

public record PastoForraje(
        String codigo,
        String nombre,
        double hectareas
) {
    public PastoForraje {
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

        if (hectareas <= 0) {
            throw new IllegalArgumentException(
                    "Las hectareas deben ser mayores a cero"
            );
        }
    }
}
