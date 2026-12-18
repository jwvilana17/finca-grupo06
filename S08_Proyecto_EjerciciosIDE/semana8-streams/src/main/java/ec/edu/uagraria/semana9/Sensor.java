package ec.edu.uagraria.semana9;

// Tarea que simula un sensor de campo: es un Runnable, NO un hilo
public class Sensor implements Runnable {

    private final String nombre;
    private final String unidad;
    private final double[] lecturas;
    private double promedio;

    public Sensor(String nombre, String unidad, double... lecturas) {
        this.nombre = nombre;
        this.unidad = unidad;
        this.lecturas = lecturas;
    }

    @Override
    public void run() {
        double suma = 0;

        for (double valor : lecturas) {
            suma += valor;

            System.out.println("[" + Thread.currentThread().getName() + "] "
                    + nombre + ": " + valor + " " + unidad);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        promedio = suma / lecturas.length;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUnidad() {
        return unidad;
    }

    public double getPromedio() {
        return promedio;
    }
}