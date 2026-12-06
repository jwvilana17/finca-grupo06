package ec.edu.uagraria.semana8.retos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Reto 01 (diapositiva 4): Crear un Stream y sumar con filtro
// Consigna:
//   1. Obtenga la lista de pesos de racimos con DatosCosechas.pesosRacimos().
//   2. Con un Stream, conserve solo los racimos de más de 40 kg.
//   3. Sume esos pesos (use mapToDouble y sum) e imprima: Peso total de racimos > 40 kg: <valor>
// Pista: Double::doubleValue convierte cada Double (objeto) en double primitivo.
public class Reto01_Racimos {
    public static void main(String[] args) {
        List<Double> pesos = DatosCosechas.pesosRacimos();

        // TODO: escriba aquí su solución

        double total = pesos.stream()
                .filter(peso -> peso > 40)
                .mapToDouble(Double::doubleValue)
                .sum();

        System.out.println("Peso total de racimos > 40 kg: " + total);
    }
}
