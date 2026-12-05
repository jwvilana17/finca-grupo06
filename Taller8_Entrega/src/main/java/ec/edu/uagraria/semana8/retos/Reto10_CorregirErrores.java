package ec.edu.uagraria.semana8.retos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Reto 10 (diapositiva 14): Corregir errores de uso de Streams
// Consigna:
//   1. Este programa compila, pero falla al ejecutarse y además una línea no imprime nada.
//   2. Ejecútelo, lea el error y corrija el código para que imprima la cantidad de registros de café y el total de kg de café.
//   3. Explique en un comentario cuál era cada error.
// Pista: Error A: ¿hay alguna operación terminal? Error B: lea el mensaje de IllegalStateException.
public class Reto10_CorregirErrores {
    public static void main(String[] args) {
       // List<Cosecha> cosechas = DatosCosechas.obtener();

        // Error A: esta línea no imprime nada
     //   cosechas.stream().peek(c -> System.out.println("Café: " + c.finca()))
      //          .filter(c -> c.cultivo().equals("Café"));

        // Error B: se reutiliza el mismo Stream
       // Stream<Cosecha> cafe = cosechas.stream().filter(c -> c.cultivo().equals("Café"));
      //  long registros = cafe.count();
      //  double kg = cafe.mapToDouble(Cosecha::kg).sum();
      //  System.out.println("Registros: " + registros + " | kg: " + kg);

        // TODO: escriba aquí su solución


        List<Cosecha> cosechas = DatosCosechas.obtener();

        // Error A: faltaba una operación terminal.
        // Las operaciones intermedias no ejecutan el flujo por sí solas.
        // Se corrige utilizando forEach() después de filter().

        cosechas.stream()
                .filter(c -> c.cultivo().equals("Café"))
                .forEach(c -> System.out.println("Café: " + c.finca()));

        // Error B: se reutilizaba el mismo Stream después de count().
        // Un Stream no puede reutilizarse después de una operación terminal.
        // Se corrige creando un nuevo Stream para cada operación.

        long registros = cosechas.stream()
                .filter(c -> c.cultivo().equals("Café"))
                .count();

        double kg = cosechas.stream()
                .filter(c -> c.cultivo().equals("Café"))
                .mapToDouble(Cosecha::kg)
                .sum();

        System.out.println("Registros: " + registros + " | kg: " + kg);
    }

}
