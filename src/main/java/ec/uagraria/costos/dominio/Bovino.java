
package ec.uagraria.costos.dominio;

public record Bovino(
        String codigo,
        String identificacion,
        String raza,
        double pesoKg
) {
    public Bovino {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException(
                    "El codigo es obligatorio"
            );
        }

        if (identificacion == null || identificacion.isBlank()) {
            throw new IllegalArgumentException(
                    "La identificacion es obligatoria"
            );
        }

        if (raza == null || raza.isBlank()) {
            throw new IllegalArgumentException(
                    "La raza es obligatoria"
            );
        }

        if (pesoKg <= 0) {
            throw new IllegalArgumentException(
                    "El peso debe ser mayor a cero"
            );
        }
    }
}
