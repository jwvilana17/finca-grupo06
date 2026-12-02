
package ec.edu.uagraria.taller8;

import java.util.List;

public class DatosCosechas {

    public static List<Cosecha> obtener() {

        return List.of(
                new Cosecha("La Esperanza", "Cacao", "Los Ríos", 1200, 3.20),
                new Cosecha("San Pedro", "Banano", "El Oro", 5000, 0.35),
                new Cosecha("El Paraíso", "Arroz", "Guayas", 3000, 0.50),
                new Cosecha("Santa Rosa", "Cacao", "Guayas", 800, 3.10),
                new Cosecha("La Fortuna", "Banano", "Los Ríos", 4000, 0.30),
                new Cosecha("Don Lucho", "Café", "Manabí", 500, 4.50),
                new Cosecha("Las Palmas", "Arroz", "Los Ríos", 2500, 0.48),
                new Cosecha("El Carmen", "Cacao", "Manabí", 1000, 3.30)
        );
    }
}
