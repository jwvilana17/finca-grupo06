
package ec.edu.uagraria.finca.servicio;

import java.util.*;

/**
 * Taller 7: Inventario del proyecto integrador GanaTrack.
 * Gestiona productos pecuarios mediante Java Collections Framework.
 */
public class Inventario {

    // 1. LIST: registra los productos en orden de llegada.
    private final List<ItemInventario> registros = new ArrayList<>();

    // 5. DEQUE: cola de bovinos pendientes de vacunacion.
    private final Deque<ItemInventario> colaDespacho = new ArrayDeque<>();

    // 1. Registrar un producto en el inventario.
    public void registrar(ItemInventario item) {
        registros.add(Objects.requireNonNull(item));
    }

    // 2. SET: obtener codigos unicos y ordenados.
    public Set<String> codigosUnicos() {
        Set<String> codigos = new TreeSet<>();

        for (ItemInventario item : registros) {
            codigos.add(item.codigo());
        }

        return codigos;
    }

    // 3. MAP: calcular cantidades totales por tipo.
    public Map<String, Double> totalPorTipo() {
        Map<String, Double> totales = new TreeMap<>();

        for (ItemInventario item : registros) {
            totales.merge(
                    item.tipo(),
                    item.cantidad(),
                    Double::sum
            );
        }

        return totales;
    }

    // 4. COMPARATOR: ordenar por cantidad descendente.
    // Si hay empate, ordenar por codigo.
    public List<ItemInventario> ordenadosPorCantidad() {

        List<ItemInventario> copia = new ArrayList<>(registros);

        copia.sort(
                Comparator.comparingDouble(ItemInventario::cantidad)
                        .reversed()
                        .thenComparing(ItemInventario::codigo)
        );

        return copia;
    }

    // 5. DEQUE: agregar bovinos a la cola de vacunacion.
    public void encolarDespacho(ItemInventario item) {
        colaDespacho.offerLast(Objects.requireNonNull(item));
    }

    // Despachar el siguiente bovino.
    public Optional<ItemInventario> despacharSiguiente() {
        return Optional.ofNullable(colaDespacho.pollFirst());
    }

    // Consultar cuantos bovinos estan pendientes.
    public int pendientesDespacho() {
        return colaDespacho.size();
    }

    // Devolver los registros como una lista inmutable.
    public List<ItemInventario> registros() {
        return List.copyOf(registros);
    }
}
