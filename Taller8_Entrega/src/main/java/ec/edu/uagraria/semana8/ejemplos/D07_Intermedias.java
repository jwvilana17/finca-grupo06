package ec.edu.uagraria.semana8.ejemplos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Diapositiva 7: Operaciones intermedias
public class D07_Intermedias {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        // map + distinct + sorted: provincias sin repetir, en orden alfabético
        List<String> provincias = cosechas.stream()
                .map(Cosecha::provincia)
                .distinct()
                .sorted()
                .toList();
        System.out.println("Provincias: " + provincias);

        // sorted con Comparator + limit: las 3 cosechas con más kg
        List<String> top3 = cosechas.stream()
                .sorted(Comparator.comparingDouble(Cosecha::kg).reversed())
                .limit(3)
                .map(c -> c.finca() + " (" + c.kg() + " kg)")
                .toList();
        System.out.println("Top 3: " + top3);

        // skip: saltar los 6 primeros registros
        List<String> ultimas = cosechas.stream()
                .skip(6)
                .map(Cosecha::finca)
                .toList();
        System.out.println("Últimas: " + ultimas);
    }
}
