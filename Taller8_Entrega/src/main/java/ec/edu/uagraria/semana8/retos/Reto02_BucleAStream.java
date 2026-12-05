package ec.edu.uagraria.semana8.retos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Reto 02 (diapositiva 6): Convertir un bucle en Stream
// Consigna:
//   1. El código cuenta, con un bucle, las cosechas de Los Ríos con más de 2000 kg.
//   2. Escriba debajo la versión con Stream (filter + count) y guarde el resultado en una variable long.
//   3. Imprima ambos resultados y compruebe que son iguales.
// Pista: count() devuelve long, no int.
public class Reto02_BucleAStream {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();
        int contador = 0;
        for (Cosecha c : cosechas) {
            if (c.provincia().equals("Los Ríos") && c.kg() > 2000) {
                contador++;
            }
        }
        System.out.println("Bucle: " + contador);

        // TODO: escriba aquí su solución

        long contadorStream = cosechas.stream()
                .filter(c -> c.provincia().equals("Los Ríos") && c.kg() > 2000)
                .count();

        System.out.println("Stream: " + contadorStream);
        System.out.println("Son iguales: " + (contador == contadorStream));
    }
}
