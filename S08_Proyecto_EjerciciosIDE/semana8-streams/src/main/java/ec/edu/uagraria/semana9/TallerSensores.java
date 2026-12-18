package ec.edu.uagraria.semana9;

public class TallerSensores {

    public static void main(String[] args) throws InterruptedException {

        Sensor humedad = new Sensor("Humedad", "%", 64, 60, 57, 55);

        Sensor temperatura = new Sensor("Temperatura", "°C", 26, 28, 30, 32);

        long inicio = System.currentTimeMillis();

        // PASO 1. COMPLETAR: crear un Thread por sensor e iniciarlos

        Thread hiloHumedad = new Thread(humedad, "Hilo-Humedad");
        Thread hiloTemperatura = new Thread(temperatura, "Hilo-Temperatura");

        hiloHumedad.start();
        hiloTemperatura.start();
        // PASO 2. COMPLETAR: esperar a que los dos hilos terminen

        hiloHumedad.join();
        hiloTemperatura.join();
        long tiempo = System.currentTimeMillis() - inicio;

        System.out.println("Promedio humedad: " + humedad.getPromedio() + " %");

        System.out.println("Promedio temperatura: "
                + temperatura.getPromedio() + " °C");

        System.out.println("Tiempo total: " + tiempo + " ms");
    }
}