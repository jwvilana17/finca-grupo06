
package ec.edu.uagraria.finca;

// Parte 1: clase generica
public class Caja<T> {

    private T contenido;

    public void guardar(T valor) {
        contenido = valor;
    }

    public T obtener() {
        return contenido;
    }

    public boolean estaVacia() {
        return contenido == null;
    }
}
