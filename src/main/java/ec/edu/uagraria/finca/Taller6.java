package ec.edu.uagraria.finca;

import java.util.List;

public class Taller6 {

    // PARTE 2: Metodo generico mostrar
    public static <T> void mostrar(String titulo, List<T> lista) {
        System.out.println("== " + titulo + " ==");

        for (T elemento : lista) {
            System.out.println(" - " + elemento);
        }
    }

    // PARTE 3: Metodo generico con limite Number
    public static <T extends Number> double sumar(List<T> lista) {
        double suma = 0;

        for (T x : lista) {
            suma += x.doubleValue();
        }

        return suma;
    }

    public static void main(String[] args) {

        // PARTE 1: Caja con String
        Caja<String> cajaCultivo = new Caja<>();
        cajaCultivo.guardar("Cacao CCN-51");

        String cultivo = cajaCultivo.obtener();
        System.out.println("Caja de texto: " + cultivo);

        // Caja con Double
        Caja<Double> cajaPeso = new Caja<>();
        cajaPeso.guardar(18.5);

        System.out.println("Caja de peso (kg): " + cajaPeso.obtener());
        System.out.println("¿Caja de peso vacia? " + cajaPeso.estaVacia());

        // PARTE 2: Listas genericas
        List<String> cultivos = List.of("Cacao", "Banano", "Arroz");
        List<Integer> sacasPorHa = List.of(60, 72, 65, 70);

        mostrar("Cultivos de la finca", cultivos);
        mostrar("Rendimiento (sacas/ha)", sacasPorHa);

        // PARTE 3: Sumar listas numericas
        List<Double> pesoRacimos = List.of(18.5, 21.0, 19.75);

        System.out.println("Total sacas: " + sumar(sacasPorHa));
        System.out.println("Total kg racimos: " + sumar(pesoRacimos));
    }
}

