
package ec.uagraria.costos;

// Interfaz sellada que permite únicamente tres tipos de cultivo.
public sealed interface Cultivo permits Banano, Cacao, Arroz {

    String nombreComun();

}
