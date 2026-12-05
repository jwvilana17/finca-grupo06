package ec.edu.uagraria.semana8.modelo;

/**
 * Registro (record) inmutable que representa una cosecha de una finca ecuatoriana.
 * Java genera automáticamente: constructor, métodos de acceso (finca(), cultivo()...),
 * equals(), hashCode() y toString().
 */
public record Cosecha(String finca, String cultivo, String provincia,
                      double kg, double precioKg) {

    // Ingreso bruto de la cosecha en dólares (kg x precio por kg)
    public double ingreso() {
        return kg * precioKg;
    }
}
