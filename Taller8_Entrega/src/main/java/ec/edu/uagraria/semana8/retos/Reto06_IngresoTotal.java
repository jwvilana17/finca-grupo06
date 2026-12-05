package ec.edu.uagraria.semana8.retos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Reto 06 (diapositiva 10): Reducción con reduce
// Consigna:
//   1. Calcule el ingreso total de todas las cosechas con map(Cosecha::ingreso) y reduce con identidad 0.0.
//   2. Con reduce sin identidad, encuentre la cosecha con MENOS kg.
//   3. Imprima ambos resultados.
// Pista: Double::sum es equivalente a la lambda (a, b) -> a + b.
public class Reto06_IngresoTotal {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        // TODO: escriba aquí su solución

        double ingresoTotal = cosechas.stream()
                .map(Cosecha::ingreso)
                .reduce(0.0, Double::sum);

        Optional<Cosecha> menorCosecha = cosechas.stream()
                .reduce((a, b) -> a.kg() <= b.kg() ? a : b);

        System.out.printf("Ingreso total: $%.2f%n", ingresoTotal);

        menorCosecha.ifPresent(c ->
                System.out.println("Cosecha con menos kg: " + c));

    }
}
