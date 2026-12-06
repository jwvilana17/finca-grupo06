package ec.edu.uagraria.semana8.ejemplos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Diapositiva 12: Collectors.partitioningBy
public class D12_PartitioningBy {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        Map<Boolean, List<String>> particion = cosechas.stream()
                .collect(Collectors.partitioningBy(
                        c -> c.kg() >= 2000,
                        Collectors.mapping(Cosecha::finca, Collectors.toList())));

        System.out.println(">= 2000 kg: " + particion.get(true));
        System.out.println("<  2000 kg: " + particion.get(false));
    }
}
