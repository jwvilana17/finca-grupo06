# ACTIVIDAD 01 - TALLER GRUPAL 8

## Integrante
Noemí Carolina Alcívar Espinoza

## Grupo
06

## Responsabilidad
Revisión de la clase `Cosecha.java`.

## Actividades asignadas
1. Identificar los cinco componentes del record `Cosecha`.
2. Explicar los métodos de acceso y el método `ingreso()`.
3. Revisar el código y documentar sus observaciones.

## Desarrollo de la actividad

Se realizó la revisión de la clase `Cosecha.java`, ubicada en el paquete `ec.edu.uagraria.semana8.modelo`. Esta clase utiliza la estructura `record` de Java para representar la información de una cosecha agrícola de manera inmutable.

Se identificaron los siguientes cinco componentes:

- `finca`: almacena el nombre de la finca.
- `cultivo`: identifica el producto agrícola.
- `provincia`: indica la provincia donde se encuentra la finca.
- `kg`: representa la cantidad de cosecha en kilogramos.
- `precioKg`: almacena el precio por kilogramo.

También se verificó que Java genera automáticamente el constructor, los métodos de acceso para consultar cada componente, y los métodos `equals()`, `hashCode()` y `toString()`.

Además, se revisó el método `ingreso()`, que multiplica la cantidad de kilogramos cosechados por el precio de cada kilogramo. Este cálculo permite conocer el ingreso bruto de una cosecha.

Como observación, la clase presenta una estructura clara y utiliza correctamente un `record` para almacenar datos. El método `ingreso()` complementa su funcionalidad al permitir calcular el valor bruto de la producción.

## Evidencia

Se adjunta una captura propia del código revisado en el archivo `evidencia.png`.

[evidencia.png]

## Estado
Actividad realizada y documentada. Evidencia pendiente de adjuntar.

## Commit sugerido
`docs: documentar clase Cosecha - Noemi`

~~~~~~~~