
package ec.edu.uagraria.finca.servicio;

/**
 * Taller 7 - Demostracion del inventario GanaTrack.
 * Grupo G06 - Gestion pecuaria.
 */
public class DemoTaller7 {

    public static void main(String[] args) {

        Inventario inv = new Inventario();

        System.out.println("======================================");
        System.out.println("UNIVERSIDAD AGRARIA DEL ECUADOR");
        System.out.println("PROGRAMACION 3 - SEMANA 7");
        System.out.println("GRUPO G06 - GANATRACK");
        System.out.println("INVENTARIO PECUARIO");
        System.out.println("======================================");

        // 1. Registrar cinco productos (List).
        inv.registrar(new ItemInventario(
                "PAS-0001", "PastoForraje",
                "Pasto de corte", 450.0));

        inv.registrar(new ItemInventario(
                "BOV-0001", "Bovino",
                "Vaca pendiente de vacunacion", 1.0));

        inv.registrar(new ItemInventario(
                "INS-0001", "InsumoPecuario",
                "Insumos veterinarios", 80.0));

        inv.registrar(new ItemInventario(
                "BOV-0002", "Bovino",
                "Novillo pendiente de vacunacion", 1.0));

        // Codigo repetido para demostrar TreeSet.
        inv.registrar(new ItemInventario(
                "PAS-0001", "PastoForraje",
                "Pasto de corte - reingreso", 50.0));

        System.out.println("\n1. REGISTROS (LIST)");
        System.out.println("Total de registros: " +
                inv.registros().size());

        // 2. Codigos unicos (Set).
        System.out.println("\n2. CODIGOS UNICOS (TREESET)");
        System.out.println(inv.codigosUnicos());

        // 3. Total de cantidades por tipo (Map).
        System.out.println("\n3. TOTAL POR TIPO (TREEMAP)");
        inv.totalPorTipo().forEach((tipo, total) ->
                System.out.println(tipo + ": " + total));

        // 4. Ordenar cantidades (Comparator).
        System.out.println("\n4. PRODUCTOS ORDENADOS");
        inv.ordenadosPorCantidad().forEach(item ->
                System.out.printf(
                        "%-12s %-18s %7.1f%n",
                        item.codigo(),
                        item.tipo(),
                        item.cantidad()
                ));

        // 5. Cola FIFO: solo bovinos para vacunacion.
        System.out.println("\n5. COLA DE VACUNACION (DEQUE)");

        inv.registros().stream()
                .filter(item -> item.tipo().equals("Bovino"))
                .forEach(inv::encolarDespacho);

        System.out.println("Bovinos pendientes: " +
                inv.pendientesDespacho());

        // Despachar el primer bovino.
        inv.despacharSiguiente().ifPresentOrElse(
                item -> System.out.println(
                        "Bovino atendido: " + item.codigo()),
                () -> System.out.println("No hay bovinos pendientes.")
        );

        System.out.println("Pendientes restantes: " +
                inv.pendientesDespacho());

        System.out.println("\n======================================");
        System.out.println("FIN DE LA DEMOSTRACION");
        System.out.println("======================================");
    }
}
