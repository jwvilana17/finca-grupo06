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

## Taller Grupal 4 — Semana 4: Refactorización SOLID, Factory y Observer

**Universidad:** Universidad Agraria del Ecuador

**Asignatura:** Programación 3 (Orientada a Objetos Avanzada)

**Grupo:** G06

**Proyecto:** GanaTrack — Sistema de gestión ganadera

**Rama de trabajo:** `taller04-solid-alertas`

**Tecnologías:** Java 21, Maven, JUnit 5, IntelliJ IDEA y Git.

### 1. Objetivo

Refactorizar el proyecto integrador GanaTrack aplicando los principios SOLID y los patrones de diseño Factory, Strategy y Observer. La implementación incorpora una fábrica de productos pecuarios y un motor que evalúa tres alertas ganaderas mediante reglas independientes y observadores.

### 2. Diagnóstico del código y refactorización

La siguiente tabla resume los aspectos de diseño revisados durante el taller. Las condiciones previas a la refactorización deben contrastarse con la versión original del repositorio.

| Pregunta | Diagnóstico y solución implementada |
|---|---|
| ¿Qué clase tiene más de un motivo para cambiar? | Se separaron las responsabilidades de dominio, cálculo de costos, creación de productos y gestión de alertas en clases y paquetes específicos. |
| ¿Dónde se utiliza `new` directamente sobre los productos del dominio? | La creación de PastoForraje, Bovino e InsumoPecuario se centralizó en FabricaProductos. Se debe comprobar que las llamadas de producción utilicen la fábrica. |
| ¿Existen umbrales o tarifas escritos directamente dentro de las reglas? | Los límites de caída de producción y despacho retenido se gestionan mediante ConfiguracionGanadera. |
| ¿Existe herencia utilizada solamente para reutilizar código? | El diseño utiliza interfaces como Cultivo, EstrategiaCosto, ReglaAlerta y ObservadorAlertas, priorizando contratos y composición. No se identificó una jerarquía de herencia innecesaria en las clases revisadas. |

### 3. Organización del proyecto

Las responsabilidades se distribuyen en cuatro paquetes principales:

- `ec.uagraria.costos.dominio`: productos, cultivos, lotes y entidades.
- `ec.uagraria.costos.fabrica`: creación de productos mediante Factory.
- `ec.uagraria.costos.reglas`: estrategias para calcular costos.
- `ec.uagraria.costos.alertas`: alertas, reglas, configuración y observadores.

Esta separación facilita el mantenimiento y reduce el acoplamiento entre componentes.

### 4. Aplicación de principios SOLID

| Principio | Clase o componente | Aplicación |
|---|---|---|
| S — Responsabilidad Única | FabricaProductos, ReglasGanaderas y CalculadoraCostos | Cada componente tiene una responsabilidad principal: crear productos, definir reglas o calcular costos. |
| O — Abierto/Cerrado | MotorAlertas y ReglaAlerta | Se pueden incorporar nuevas reglas mediante agregarRegla sin modificar el mecanismo general de evaluación. |
| L — Sustitución de Liskov | Cultivo, Arroz, Banano y Cacao | Las implementaciones de Cultivo pueden utilizarse a través del contrato nombreComun(). |
| I — Segregación de Interfaces | EstrategiaCosto, ReglaAlerta y ObservadorAlertas | Las interfaces presentan contratos pequeños y específicos para cada función. |
| D — Inversión de Dependencias | MotorAlertas | El motor trabaja con las interfaces ReglaAlerta y ObservadorAlertas, en lugar de depender directamente de implementaciones concretas. |

### 5. Patrón Factory

La clase `FabricaProductos` centraliza la creación de los productos pecuarios mediante el método estático `crear(...)`.

El enum `TipoProducto` contempla tres opciones:

- `PASTO_FORRAJE`
- `BOVINO`
- `INSUMO_PECUARIO`

La fábrica utiliza una expresión switch para seleccionar el producto y `Trazable.generarCodigo(...)` para generar códigos de identificación.

La fábrica permite organizar la construcción de los objetos y concentrar los cambios relacionados con su creación.

### 6. Patrón Strategy

El proyecto utiliza la interfaz `EstrategiaCosto`, que define el método `calcular(Lote lote)`.

La clase `Estrategias` proporciona distintas opciones de cálculo, entre ellas costo directo, costo con mano de obra, costo por hectárea y variantes con subsidio o IVA.

La clase `CalculadoraCostos` recibe una estrategia y la utiliza para efectuar el cálculo, permitiendo cambiar el algoritmo sin modificar la estructura principal de la calculadora.

### 7. Patrón Observer y motor de alertas

La clase `MotorAlertas` permite registrar reglas mediante `agregarRegla(...)` y observadores mediante `suscribir(...)`.

Las reglas son representadas por la interfaz `ReglaAlerta` y los observadores por la interfaz `ObservadorAlertas`.

Se implementaron dos canales de notificación:

1. Salida de alertas por consola.
2. Almacenamiento de alertas en una bitácora en memoria mediante una lista.

La prueba `motorNotificaATodosLosObservadores` confirmó que ambos observadores reciben la misma alerta.

### 8. Alertas ganaderas y justificación de umbrales

| Alerta | Condición de activación | Justificación |
|---|---|---|
| VACUNA_VENCIDA | La fecha de vencimiento es anterior a la fecha actual. | Permite identificar una vacuna vencida y generar una advertencia para revisar el estado sanitario registrado. |
| CAIDA_PRODUCCION | La reducción de producción supera el 20% respecto del valor anterior. | El 20% se utiliza como umbral de demostración configurable para identificar disminuciones relevantes. |
| DESPACHO_RETENIDO | El despacho permanece retenido más de 3 días. | Tres días constituyen un límite operativo de ejemplo para advertir posibles demoras en la logística. |

Los valores del 20% y tres días son parámetros de simulación del taller; no se presentan como estándares veterinarios ni comerciales universales.

Los umbrales se administran mediante `ConfiguracionGanadera.INSTANCIA`, implementada como Singleton con un enum.

### 9. Pruebas unitarias JUnit 5

Se implementaron y ejecutaron pruebas para verificar la fabricación de productos y el funcionamiento del motor de alertas.

**FabricaProductosTest:**

- 3 pruebas ejecutadas correctamente.

**MotorAlertasTest:**

- Vacuna vencida: genera alerta.
- Vacuna en la fecha límite: no genera alerta.
- Caída de producción superior al umbral: genera alerta.
- Caída de producción igual al umbral: no genera alerta.
- Despacho retenido superior al límite: genera alerta.
- Despacho retenido igual al límite: no genera alerta.
- Dos observadores: ambos reciben la alerta.

**Resultados verificados:**

- `FabricaProductosTest`: 3 pruebas exitosas.
- `MotorAlertasTest`: 7 pruebas exitosas.
- Verificación Maven: `BUILD SUCCESS`.

La verificación Maven se ejecutó desde el panel Lifecycle de IntelliJ IDEA.

### 10. Diagrama UML

El diagrama UML de la Unidad 1 está ubicado en:

`docs/uml-unidad1.png`

Representa los componentes del dominio, Factory, Strategy y Observer, junto con sus relaciones estructurales y dependencias.

### 11. Uso de inteligencia artificial

Se utilizó ChatGPT como herramienta de apoyo durante la elaboración del taller, principalmente para interpretar los requisitos, organizar la implementación de las pruebas JUnit 5, orientar la documentación técnica y preparar el diagrama UML.

Los resultados de las pruebas fueron ejecutados y comprobados en IntelliJ IDEA. La verificación del proyecto con Maven finalizó con `BUILD SUCCESS`.

La revisión final del código, los cambios del repositorio y la aprobación del pull request corresponden a los integrantes del grupo.

### 12. Control final de entrega

- [x] Organizar el proyecto en paquetes según responsabilidades.
- [x] Implementar las tres reglas de alertas ganaderas.
- [x] Implementar configuración de umbrales.
- [x] Registrar dos observadores.
- [x] Ejecutar tres pruebas de FabricaProductosTest.
- [x] Ejecutar siete pruebas de MotorAlertasTest.
- [x] Ejecutar la verificación Maven con BUILD SUCCESS.
- [x] Guardar el diagrama UML en docs/uml-unidad1.png.
- [ ] Verificar el uso de FabricaProductos en todo el código de producción.
- [ ] Completar la asignación de roles del Taller 4.
- [ ] Revisar el README y confirmar los cambios.
- [ ] Realizar el commit y subir la rama a GitHub.
- [ ] Crear el pull request hacia main.
- [ ] Obtener la revisión técnica de otro integrante y fusionar.
- [ ] Preparar el PDF de evidencias de máximo tres páginas.