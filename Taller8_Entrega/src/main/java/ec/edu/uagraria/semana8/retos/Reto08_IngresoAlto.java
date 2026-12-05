package ec.edu.uagraria.semana8.retos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Reto 08 (diapositiva 12): partitioningBy con counting
// Consigna:
//   1. Divida las cosechas en dos grupos: ingreso mayor o igual a 2500 USD y menor.
//   2. Cada grupo debe mostrar solo la CANTIDAD de cosechas (Collectors.counting()).
//   3. Imprima el mapa y luego cuántas tienen ingreso alto.
// Pista: particion.get(true) devuelve la cantidad del grupo que cumple la condición.
public class Reto08_IngresoAlto {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        // TODO: escriba aquí su solución

        Map<Boolean, Long> particion = cosechas.stream()
                .collect(Collectors.partitioningBy(
                        c -> c.ingreso() >= 2500,
                        Collectors.counting()
                ));

        System.out.println(particion);
        System.out.println("Cosechas con ingreso alto: " + particion.get(true));
    }
}
