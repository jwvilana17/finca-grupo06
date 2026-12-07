# Análisis de necesidades y requisitos – GanaTrack

## 1. Descripción del módulo

El módulo de inventario pecuario de GanaTrack permite registrar y organizar los elementos que forman parte del inventario de una finca. Su propósito es facilitar el control de productos, identificar los registros mediante códigos, calcular cantidades por categoría y gestionar los bovinos que se encuentran pendientes de vacunación.

## 2. Datos que debe manejar el inventario

Los elementos registrados en el inventario deben contener los siguientes datos:

- **Código:** identificador del elemento del inventario.
- **Tipo:** categoría a la que pertenece el elemento.
- **Descripción:** información que permite identificarlo.
- **Cantidad:** cantidad registrada del elemento.

## 3. Necesidades identificadas

- Registrar los productos o elementos del inventario.
- Mantener los registros de los movimientos ingresados.
- Evitar la repetición de códigos en el listado de códigos únicos.
- Obtener cantidades acumuladas por tipo.
- Ordenar los registros según sus cantidades.
- Organizar los bovinos pendientes de vacunación para su atención.

## 4. Casos de uso del módulo

**Registrar elemento:** permite ingresar un elemento con su código, tipo, descripción y cantidad.

**Consultar registros:** permite visualizar los elementos ingresados al inventario.

**Consultar códigos únicos:** permite obtener los códigos sin duplicados.

**Consultar totales por tipo:** permite conocer las cantidades acumuladas de cada categoría.

**Ordenar inventario:** permite visualizar los elementos ordenados según la cantidad registrada.

**Gestionar vacunación:** permite organizar los bovinos pendientes y atenderlos según el orden de ingreso.

## 5. Resultado del análisis

El análisis permite identificar las principales necesidades del inventario pecuario y relacionarlas con las funciones implementadas mediante Java Collections Framework. Estas operaciones contribuyen a organizar la información y facilitar el control de los registros de GanaTrack.