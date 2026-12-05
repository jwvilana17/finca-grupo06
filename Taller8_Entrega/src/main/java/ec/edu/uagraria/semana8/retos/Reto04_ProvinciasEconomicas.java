package ec.edu.uagraria.semana8.retos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Reto 04 (diapositiva 8): filter + map + toList
// Consigna:
//   1. Obtenga las provincias de las cosechas cuyo precio por kg sea menor a 1,00 USD.
//   2. No deben repetirse y deben salir en orden alfabético.
//   3. Imprima: Provincias con precio < $1: <lista>
// Pista: Primero filtre por precioKg(), luego transforme con map(Cosecha::provincia).
public class Reto04_ProvinciasEconomicas {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        // TODO: escriba aquí su solución
        List<String> provincias = cosechas.stream()
                .filter(c -> c.precioKg() < 1.00)
                .map(Cosecha::provincia)
                .distinct()
                .sorted()
                .toList();

        System.out.println("Provincias con precio < $1: " + provincias);
    }
}
