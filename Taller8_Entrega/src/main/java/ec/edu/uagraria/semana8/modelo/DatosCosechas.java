package ec.edu.uagraria.semana8.modelo;

import java.util.List;

/** Fuente de datos de la Semana 8 (precios referenciales, con fines didácticos). */
public class DatosCosechas {

    public static List<Cosecha> obtener() {
        return List.of(
            new Cosecha("La Esperanza", "Cacao",  "Los Ríos", 1200, 3.20),
            new Cosecha("San Pedro",    "Banano", "El Oro",   5000, 0.35),
            new Cosecha("El Paraíso",   "Arroz",  "Guayas",   3000, 0.50),
            new Cosecha("Santa Rosa",   "Cacao",  "Guayas",    800, 3.10),
            new Cosecha("La Fortuna",   "Banano", "Los Ríos", 4000, 0.30),
            new Cosecha("Don Lucho",    "Café",   "Manabí",    500, 4.50),
            new Cosecha("Las Palmas",   "Arroz",  "Los Ríos", 2500, 0.48),
            new Cosecha("El Carmen",    "Cacao",  "Manabí",   1000, 3.30)
        );
    }

    /** Pesos (kg) de racimos de banano registrados en una empacadora de El Oro. */
    public static List<Double> pesosRacimos() {
        return List.of(38.5, 42.0, 35.2, 47.8, 40.1, 33.9, 45.6);
    }

    /** Insumos solicitados a bodega durante la semana (con repetidos). */
    public static List<String> insumos() {
        return List.of("urea", "cal agrícola", "urea", "fosfato", "sulfato", "cal agrícola", "potasio");
    }
}
