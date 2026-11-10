
package ec.uagraria.costos.alertas;

@FunctionalInterface
public interface ObservadorAlertas {

    void notificar(Alerta alerta);

}
