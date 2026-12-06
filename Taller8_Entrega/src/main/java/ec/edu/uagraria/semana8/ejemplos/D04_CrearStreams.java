package ec.edu.uagraria.semana8.ejemplos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Diapositiva 4: ¿Qué es un Stream? Formas de crear un Stream
public class D04_CrearStreams {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        // 1. Desde una colección: el método stream() de List
        long total = cosechas.stream().count();
        System.out.println("Registros desde la lista: " + total);

        // 2. Desde valores sueltos: Stream.of
        Stream.of("Cacao", "Banano", "Arroz").forEach(c -> System.out.println("Cultivo: " + c));

        // 3. Desde un arreglo: Arrays.stream
        double[] lluvias = {12.5, 0.0, 8.5, 20.0};
        System.out.println("Lluvia total (mm): " + Arrays.stream(lluvias).sum());

        // 4. Un rango de números: IntStream.range (el límite superior es exclusivo)
        System.out.println("Semanas del ciclo: " + IntStream.range(1, 6).boxed().toList());

        // 5. El Stream no modifica la fuente
        cosechas.stream().filter(c -> c.kg() > 2000).count();
        System.out.println("La lista sigue con " + cosechas.size() + " cosechas");
    }
}
