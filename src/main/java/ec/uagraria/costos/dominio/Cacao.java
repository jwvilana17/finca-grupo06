
package ec.uagraria.costos.dominio;

public record Cacao(String variedad, boolean organico)
        implements Cultivo {

    @Override
    public String nombreComun() {
        return "Cacao " + variedad;
    }
}
