
package ec.uagraria.costos.alertas;

public enum ConfiguracionGanadera {

    INSTANCIA;

    private double porcentajeCaidaProduccion = 20.0;

    private int diasMaximosDespachoRetenido = 3;

    public double getPorcentajeCaidaProduccion() {
        return porcentajeCaidaProduccion;
    }

    public void cambiarPorcentajeCaidaProduccion(
            double porcentaje) {

        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException(
                    "El porcentaje debe estar entre 0 y 100"
            );
        }

        this.porcentajeCaidaProduccion = porcentaje;
    }

    public int getDiasMaximosDespachoRetenido() {
        return diasMaximosDespachoRetenido;
    }

    public void cambiarDiasMaximosDespachoRetenido(
            int dias) {

        if (dias < 0) {
            throw new IllegalArgumentException(
                    "Los dias no pueden ser negativos"
            );
        }

        this.diasMaximosDespachoRetenido = dias;
    }
}
