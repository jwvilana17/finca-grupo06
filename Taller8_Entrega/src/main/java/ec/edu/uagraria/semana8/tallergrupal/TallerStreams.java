package ec.edu.uagraria.semana8.tallergrupal;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

public class TallerStreams {
    public static void main(String[] args) {

        List<Cosecha> cosechas = DatosCosechas.obtener();

        cosechas.stream()
                .collect(Collectors.groupingBy(
                        Cosecha::provincia,
                        Collectors.summingDouble(Cosecha::kg)
                ))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(e -> System.out.println(
                        e.getKey() + " -> " + e.getValue() + " kg"
                ));
    }
}