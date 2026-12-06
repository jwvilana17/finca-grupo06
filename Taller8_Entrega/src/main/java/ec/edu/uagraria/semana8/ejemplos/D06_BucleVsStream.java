package ec.edu.uagraria.semana8.ejemplos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Diapositiva 6: Bucle tradicional vs Stream
public class D06_BucleVsStream {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        // Versión imperativa (bucle for-each con acumulador)
        double totalBucle = 0;
        for (Cosecha c : cosechas) {
            if (c.cultivo().equals("Cacao")) {
                totalBucle += c.kg();
            }
        }

        // Versión declarativa (Stream)
        double totalStream = cosechas.stream()
                .filter(c -> c.cultivo().equals("Cacao"))
                .mapToDouble(Cosecha::kg)
                .sum();

        System.out.println("Bucle:  " + totalBucle);
        System.out.println("Stream: " + totalStream);
        System.out.println("¿Iguales? " + (totalBucle == totalStream));
    }
}
