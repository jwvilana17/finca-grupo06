package ec.edu.uagraria.semana8.ejemplos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Diapositiva 11: Collectors.groupingBy
public class D11_GroupingBy {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        Map<String, Double> kgPorCultivo = cosechas.stream()
                .collect(Collectors.groupingBy(Cosecha::cultivo, TreeMap::new,
                         Collectors.summingDouble(Cosecha::kg)));
        System.out.println("kg por cultivo: " + kgPorCultivo);

        Map<String, Long> conteo = cosechas.stream()
                .collect(Collectors.groupingBy(Cosecha::cultivo, TreeMap::new,
                         Collectors.counting()));
        System.out.println("Registros: " + conteo);

        Map<String, Double> promedio = cosechas.stream()
                .collect(Collectors.groupingBy(Cosecha::cultivo, TreeMap::new,
                         Collectors.averagingDouble(Cosecha::kg)));
        System.out.println("Promedio kg: " + promedio);
    }
}
