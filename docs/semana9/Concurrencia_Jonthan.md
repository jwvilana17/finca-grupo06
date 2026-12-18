# Taller 9 – Concurrencia y tiempos de ejecución

**Universidad Agraria del Ecuador**

**Asignatura:** Programación 3

**Grupo:** 06

**Integrante:** Jonthan José Duche Juela

## Objetivo

Analizar la ejecución concurrente de dos sensores agrícolas mediante hilos en Java.

## Desarrollo

La clase Sensor implementa la interfaz Runnable, que permite definir las tareas que ejecutará cada hilo mediante el método run().

La clase TallerSensores utiliza dos objetos Thread para procesar las lecturas de humedad y temperatura.

El método start() inicia la ejecución de cada hilo, mientras que join() permite que el programa principal espere hasta que ambos hilos terminen.

El método Thread.sleep(500) simula una espera de 500 milisegundos por cada lectura.

## Análisis de tiempos

Considerando cuatro lecturas por sensor:

- Tiempo secuencial teórico: 4000 ms.
- Tiempo concurrente teórico: 2000 ms.
- Reducción estimada del tiempo: 50 %.

Estos valores son estimaciones teóricas y pueden variar según las condiciones de ejecución del programa.

## Conclusión

La concurrencia permite optimizar el tiempo de procesamiento de tareas independientes. La utilización de start() y join() facilita la ejecución y sincronización de los sensores agrícolas, permitiendo obtener sus resultados una vez finalizadas las lecturas.
