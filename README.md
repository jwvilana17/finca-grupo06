# Taller grupal — Programación 3, Semana 1

**Universidad:** Universidad Agraria del Ecuador  
**Asignatura:** Programación 3 (Orientada a Objetos Avanzada)  
**Grupo:** 06  
**Proyecto Maven:** `finca-grupo06`  
**GroupId:** `ec.edu.uagraria.prog3`  
**Paquete Java:** `ec.edu.uagraria.finca`

## Integrantes y roles

| Nombre y apellido | Rol | Usuario GitHub |
|---|---|---|
| ALCIVAR ESPINOZA NOEMI | Líder de integración | [Completar] |
| DUCHE JUELA JONATHAN JOSÉ | Responsable de pruebas | [Completar] |
| QUIMI GARCÍA RICHARD ARMANDO | Responsable de documentación | [Completar] |
| QUIÑONEZ VIVEROS KARELYS BEATRIZ | Verificador / otro rol | [Completar] |
| TAPIA TOALA MELINA ESTEANIA | Verificador / otro rol | [Completar] |
| JUAN VILAÑA CHUNGANDRO | Verificador / otro rol | `jwvilana17` |

## Versiones registradas según el informe

| Integrante | Java informado | Git informado | IntelliJ IDEA |
|---|---|---|---|
| ALCIVAR ESPINOZA NOEMI | [Completar con captura real] | [Completar] | [Completar] |
| DUCHE JUELA JONATHAN JOSÉ | [Completar con captura real] | [Completar] | [Completar] |
| QUIMI GARCÍA RICHARD ARMANDO | [Completar con captura real] | [Completar] | [Completar] |
| QUIÑONEZ VIVEROS KARELYS BEATRIZ | [Completar con captura real] | [Completar] | [Completar] |
| TAPIA TOALA MELINA ESTEANIA | [Completar con captura real] | [Completar] | [Completar] |
| JUAN VILAÑA CHUNGANDRO | OpenJDK 21 | `git version 2.55.0.windows.5` | IntelliJ IDEA 2026.2.3 |

**Importante:** el informe registra OpenJDK 27 para Juan Vilaña, pero la guía del taller exige JDK 21. Para ajustarse a la actividad, instale JDK 21 y configúrelo como Project SDK y Maven JDK antes de ejecutar las pruebas. No es necesario desinstalar Java 27.

## Descripción de la implementación

La clase `Parcela` guarda el código y la cantidad de hectáreas. El constructor rechaza valores de hectáreas menores o iguales a cero mediante `IllegalArgumentException`. El método `areaEnMetrosCuadrados()` convierte hectáreas a metros cuadrados multiplicando por 10 000.

## Ejecutar las pruebas

1. Abrir la carpeta `finca-grupo06` en IntelliJ IDEA.
2. Configurar JDK 21 como Project SDK y como JDK de Maven.
3. Esperar a que IntelliJ sincronice `pom.xml`.
4. En la ventana Maven, abrir **Lifecycle** y ejecutar **test**; alternativamente, usar `mvn test` desde la terminal.
5. Revisar la consola. La entrega debe incluir una captura real donde aparezca `BUILD SUCCESS`.

Las pruebas incluidas comprueban la conversión de hectáreas y el rechazo de valores no positivos. Se han agregado archivos de prueba con nombres relacionados con los integrantes como punto de partida. **Cada integrante debe revisar y comprender su archivo, confirmarlo desde su propia cuenta y realizar su propio commit**; los archivos presentes en el ZIP no sustituyen esa evidencia individual.

## Repositorio GitHub

**Repositorio privado previsto:** `finca-grupo06`  
**URL definitiva:** [Pegar la URL real del repositorio después de crearlo]

El líder debe crear el repositorio privado, agregar al docente y a todos los integrantes como colaboradores. Cada integrante debe publicar su aporte desde su propia cuenta. Para cada aporte, después de revisar y guardar su prueba:

```bash
git add .
git commit -m "Agrega prueba de Apellido"
git pull --rebase
git push
```

## Lista de verificación

- [ ] Confirmar JDK 21 en cada equipo y registrar capturas auténticas de `java -version` y `git --version`.
- [ ] Completar los usuarios GitHub de los integrantes.
- [ ] Cada integrante revisa y publica su propia clase de prueba y commit.
- [ ] Ejecutar todas las pruebas y guardar captura real de `BUILD SUCCESS`.
- [ ] Agregar al docente como colaborador del repositorio privado.
- [ ] Guardar captura de `git log --oneline` donde se vea un commit por integrante.
- [ ] Completar el enlace real de GitHub y el informe antes de entregar.
