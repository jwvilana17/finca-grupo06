package ec.edu.uagraria.semana8.retos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Reto 03 (diapositiva 7): Operaciones intermedias encadenadas
// Consigna:
//   1. Obtenga los insumos con DatosCosechas.insumos() (hay repetidos).
//   2. Construya un pipeline que: elimine repetidos, ordene alfabéticamente, convierta a MAYÚSCULAS y tome solo los 3 primeros.
//   3. Imprima la lista resultante.
// Pista: Use distinct(), sorted(), map(String::toUpperCase) y limit(3).
public class Reto03_Insumos {
    public static void main(String[] args) {
        List<String> insumos = DatosCosechas.insumos();

        // TODO: escriba aquí su solución
        List<String> resultado = insumos.stream()
                .distinct()
                .sorted()
                .map(String::toUpperCase)
                .limit(3)
                .toList();

        System.out.println(resultado);
    }
}
