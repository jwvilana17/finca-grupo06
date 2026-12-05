package ec.edu.uagraria.semana8.ejemplos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Diapositiva 14: Evaluación perezosa y reutilización
public class D14_Lazy {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        Stream<Cosecha> s = cosechas.stream()
                .peek(c -> System.out.println("  revisando " + c.finca()))
                .filter(c -> c.kg() > 4000);
        System.out.println("Pipeline creado: aún no se revisa nada");

        Optional<Cosecha> primera = s.findFirst();   // aquí se ejecuta
        System.out.println("Primera > 4000 kg: " + primera.map(Cosecha::finca).orElse("ninguna"));

        try {
            s.count();   // el Stream ya fue consumido
        } catch (IllegalStateException ex) {
            System.out.println("Error al reutilizar: " + ex.getMessage());
        }
    }
}
