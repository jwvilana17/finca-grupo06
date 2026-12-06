package ec.edu.uagraria.semana8.ejemplos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Diapositiva 13: Caso integrador: ranking de ingresos por cultivo
public class D13_Ranking {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        cosechas.stream()
                .collect(Collectors.groupingBy(Cosecha::cultivo,
                         Collectors.summingDouble(Cosecha::ingreso)))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(e -> System.out.printf(Locale.US, "%-7s $%,10.2f%n", e.getKey(), e.getValue()));
    }
}
