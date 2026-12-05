package ec.edu.uagraria.semana8.retos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Reto 09 (diapositiva 13): Ranking con groupingBy + sorted + limit
// Consigna:
//   1. Calcule el total de kg por cultivo con groupingBy y summingDouble.
//   2. Ordene las entradas del mapa de mayor a menor total.
//   3. Muestre solo los 2 primeros con el formato: <cultivo>: <kg> kg
// Pista: Recuerde: un Map no tiene stream(); use entrySet().stream().
public class Reto09_TopCultivosKg {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        // TODO: escriba aquí su solución

        Map<String, Double> totalPorCultivo = cosechas.stream()
                .collect(Collectors.groupingBy(
                        Cosecha::cultivo,
                        Collectors.summingDouble(Cosecha::kg)
                ));

        totalPorCultivo.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(2)
                .forEach(e -> System.out.println(e.getKey() + ": " + e.getValue() + " kg"));
    }
}
