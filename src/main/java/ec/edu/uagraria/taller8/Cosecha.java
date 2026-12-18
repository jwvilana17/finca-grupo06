
package ec.edu.uagraria.taller8;

public record Cosecha(
        String finca,
        String cultivo,
        String provincia,
        double kg,
        double precioKg
) {
    public double ingreso() {
        return kg * precioKg;
    }
}
