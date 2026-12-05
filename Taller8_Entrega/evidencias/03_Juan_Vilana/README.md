# ACTIVIDAD 03 - TALLER GRUPAL 8

## Integrante
Juan Wladimir Vilaña Chungandro

## Grupo
06

## Usuario de GitHub
jwvilana17

## Responsabilidad
Implementación del pipeline Streams API para calcular
el total de kilogramos cosechados por provincia.

## Objetivo
Desarrollar un programa en Java que agrupe las cosechas
por provincia, sume sus kilogramos y presente los
resultados ordenados de mayor a menor.

## Desarrollo de la actividad

1. Se creó el paquete tallergrupal en IntelliJ IDEA.
2. Se creó la clase TallerStreams.java.
3. Se utilizaron las clases Cosecha y DatosCosechas.
4. Se implementó Collectors.groupingBy() para agrupar
   las cosechas por provincia.
5. Se utilizó Collectors.summingDouble() para sumar
   los kilogramos de cada provincia.
6. Se aplicó sorted() y reversed() para ordenar los
   resultados de mayor a menor.
7. Se ejecutó el programa y se comprobó su funcionamiento.

## Resultados obtenidos

| Provincia | Total de kg |
|-----------|------------:|
| Los Ríos  | 7700 |
| El Oro    | 5000 |
| Guayas    | 3800 |
| Manabí    | 1500 |
| TOTAL     | 18000 |

## Evidencia de ejecución

![Ejecución de TallerStreams](evidencia_juan.png)

## Conclusión individual

La implementación del pipeline permitió agrupar
las cosechas por provincia y calcular sus totales
mediante la API Stream de Java. El programa presentó
los resultados en orden descendente y se ejecutó
correctamente, obteniendo una producción total
de 18000 kg.

Se utilizó inteligencia artificial como herramienta
de apoyo y consulta para el desarrollo del ejercicio.

## Estado
Actividad de programación completada.


## Solicitud de revisión

- Verificar el funcionamiento del pipeline Streams API.
- Comprobar la agrupación de cosechas por provincia.
- Validar el ordenamiento descendente.
- Comprobar el total de producción de 18000 kg.

Estado: pendiente de revisión grupal.


