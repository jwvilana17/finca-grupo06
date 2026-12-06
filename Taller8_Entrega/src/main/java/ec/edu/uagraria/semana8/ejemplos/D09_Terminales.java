package ec.edu.uagraria.semana8.ejemplos;

import ec.edu.uagraria.semana8.modelo.*;
import java.util.*;
import java.util.stream.*;

// Diapositiva 9: Operaciones terminales
public class D09_Terminales {
    public static void main(String[] args) {
        List<Cosecha> cosechas = DatosCosechas.obtener();

        long cantidad = cosechas.stream().count();
        DoubleSummaryStatistics st = cosechas.stream()
                .mapToDouble(Cosecha::kg)
                .summaryStatistics();
        System.out.println("Registros: " + cantidad);
        System.out.println("Suma=" + st.getSum() + " Promedio=" + st.getAverage()
                + " Min=" + st.getMin() + " Max=" + st.getMax());

        boolean hayCafe = cosechas.stream().anyMatch(c -> c.cultivo().equals("Café"));
        boolean todosPositivos = cosechas.stream().allMatch(c -> c.kg() > 0);
        boolean ningunaPichincha = cosechas.stream().noneMatch(c -> c.provincia().equals("Pichincha"));
        System.out.println("anyMatch=" + hayCafe + " allMatch=" + todosPositivos + " noneMatch=" + ningunaPichincha);

        Optional<Cosecha> primera = cosechas.stream()
                .filter(c -> c.provincia().equals("Manabí"))
                .findFirst();
        System.out.println("Primera de Manabí: " + primera.map(Cosecha::finca).orElse("ninguna"));
    }
}
