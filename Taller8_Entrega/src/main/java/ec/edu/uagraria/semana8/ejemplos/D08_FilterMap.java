package ec.edu.uagraria.semana8.ejemplos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Diapositiva 8: Ejemplo filter + map + toList
public class D08_FilterMap {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        List<String> fincas = cosechas.stream()
                .filter(c -> c.cultivo().equals("Cacao"))
                .filter(c -> c.kg() > 900)
                .map(Cosecha::finca)
                .toList();

        System.out.println(fincas);
    }
}
