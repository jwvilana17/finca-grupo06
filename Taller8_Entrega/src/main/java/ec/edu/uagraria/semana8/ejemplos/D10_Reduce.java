package ec.edu.uagraria.semana8.ejemplos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Diapositiva 10: Reducción con reduce
public class D10_Reduce {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        // reduce con identidad (0.0) y acumulador
        double totalKg = cosechas.stream()
                .map(Cosecha::kg)
                .reduce(0.0, (acum, kg) -> acum + kg);
        System.out.println("Total kg: " + totalKg);

        // reduce sin identidad: devuelve Optional
        Optional<Cosecha> mayor = cosechas.stream()
                .reduce((a, b) -> a.ingreso() >= b.ingreso() ? a : b);
        mayor.ifPresent(c -> System.out.println("Mayor ingreso: " + c.finca() + " $" + c.ingreso()));
    }
}
