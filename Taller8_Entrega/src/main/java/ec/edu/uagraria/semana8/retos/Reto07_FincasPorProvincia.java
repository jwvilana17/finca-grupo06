package ec.edu.uagraria.semana8.retos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Reto 07 (diapositiva 11): groupingBy con mapping
// Consigna:
//   1. Agrupe las cosechas por provincia (claves en orden alfabético con TreeMap::new).
//   2. En lugar de objetos Cosecha, cada grupo debe contener la lista de NOMBRES de las fincas (Collectors.mapping).
//   3. Imprima el mapa resultante.
// Pista: Collectors.mapping(Cosecha::finca, Collectors.toList()) es el colector descendente.
public class Reto07_FincasPorProvincia {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        // TODO: escriba aquí su solución

        Map<String, List<String>> fincasPorProvincia = cosechas.stream()
                .collect(Collectors.groupingBy(
                        Cosecha::provincia,
                        TreeMap::new,
                        Collectors.mapping(Cosecha::finca, Collectors.toList())
                ));

        System.out.println(fincasPorProvincia);
    }
}
