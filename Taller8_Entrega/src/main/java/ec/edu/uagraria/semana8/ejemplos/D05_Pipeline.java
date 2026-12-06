package ec.edu.uagraria.semana8.ejemplos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Diapositiva 5: Anatomía de un pipeline
public class D05_Pipeline {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        double totalCacao = cosechas.stream()              // fuente
                .filter(c -> c.cultivo().equals("Cacao"))   // intermedia
                .mapToDouble(Cosecha::kg)                    // intermedia
                .sum();                                      // terminal

        System.out.println("Total de cacao: " + totalCacao + " kg");
    }
}
