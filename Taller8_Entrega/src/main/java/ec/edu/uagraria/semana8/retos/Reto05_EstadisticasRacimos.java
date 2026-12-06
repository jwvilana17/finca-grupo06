package ec.edu.uagraria.semana8.retos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Reto 05 (diapositiva 9): Operaciones terminales sobre números
// Consigna:
//   1. Con los pesos de racimos, obtenga: cantidad, promedio y peso máximo (use summaryStatistics).
//   2. Verifique con anyMatch si algún racimo supera los 50 kg.
//   3. Imprima el promedio con 2 decimales.
// Pista: summaryStatistics() entrega getCount(), getAverage() y getMax() en un solo recorrido.
public class Reto05_EstadisticasRacimos {
    public static void main(String[] args) {
        List<Double> pesos = DatosCosechas.pesosRacimos();

        // TODO: escriba aquí su solución

        DoubleSummaryStatistics estadisticas = pesos.stream()
                .mapToDouble(Double::doubleValue)
                .summaryStatistics();

        boolean supera50 = pesos.stream()
                .anyMatch(peso -> peso > 50);

        System.out.println("Cantidad: " + estadisticas.getCount());
        System.out.printf("Promedio: %.2f kg%n", estadisticas.getAverage());
        System.out.println("Peso máximo: " + estadisticas.getMax() + " kg");
        System.out.println("¿Algún racimo supera los 50 kg?: " + supera50);
    }
}
