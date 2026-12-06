package ec.edu.uagraria.semana8.ejemplos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Diapositiva 15: Actividad en clase: reto relámpago
public class D15_Actividad {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        // 1) Registros en Los Ríos
        long n = cosechas.stream().filter(c -> c.provincia().equals("Los Ríos")).count();
        System.out.println("1) " + n);

        // 2) Promedio de kg
        double prom = cosechas.stream().mapToDouble(Cosecha::kg).average().orElse(0);
        System.out.println("2) " + prom);

        // 3) Fincas con ingreso mayor a $2500
        List<String> r = cosechas.stream().filter(c -> c.ingreso() > 2500).map(Cosecha::finca).toList();
        System.out.println("3) " + r);

        // 4) Registros por provincia
        Map<String, Long> m = cosechas.stream()
                .collect(Collectors.groupingBy(Cosecha::provincia, TreeMap::new, Collectors.counting()));
        System.out.println("4) " + m);
    }
}
