
package ec.uagraria.costos;

import ec.uagraria.costos.alertas.*;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.*;

class MotorAlertasTest {

    private static final Clock RELOJ = Clock.fixed(
            Instant.parse("2026-11-09T12:00:00Z"),
            ZoneOffset.UTC
    );

    private DatosGanaderos datos(
            LocalDate vencimiento,
            double anterior,
            double actual,
            int diasRetenido) {

        return new DatosGanaderos(
                "BOV-001",
                vencimiento,
                anterior,
                actual,
                diasRetenido
        );
    }

    @Test
    void vacunaVencidaGeneraAlerta() {
        var bovino = datos(
                LocalDate.of(2026, 11, 8), 100, 100, 0);

        assertTrue(
                ReglasGanaderas.vacunaVencida(RELOJ)
                        .evaluar(bovino).isPresent()
        );
    }

    @Test
    void vacunaNoVencidaEnFechaLimite() {
        var bovino = datos(
                LocalDate.of(2026, 11, 9), 100, 100, 0);

        assertTrue(
                ReglasGanaderas.vacunaVencida(RELOJ)
                        .evaluar(bovino).isEmpty()
        );
    }

    @Test
    void caidaProduccionGeneraAlerta() {
        ConfiguracionGanadera.INSTANCIA
                .cambiarPorcentajeCaidaProduccion(20);

        var bovino = datos(
                LocalDate.of(2026, 12, 1), 100, 70, 0);

        assertTrue(
                ReglasGanaderas.caidaProduccion()
                        .evaluar(bovino).isPresent()
        );
    }

    @Test
    void caidaProduccionEnUmbralNoGeneraAlerta() {
        ConfiguracionGanadera.INSTANCIA
                .cambiarPorcentajeCaidaProduccion(20);

        var bovino = datos(
                LocalDate.of(2026, 12, 1), 100, 80, 0);

        assertTrue(
                ReglasGanaderas.caidaProduccion()
                        .evaluar(bovino).isEmpty()
        );
    }

    @Test
    void despachoRetenidoGeneraAlerta() {
        ConfiguracionGanadera.INSTANCIA
                .cambiarDiasMaximosDespachoRetenido(3);

        var bovino = datos(
                LocalDate.of(2026, 12, 1), 100, 100, 5);

        assertTrue(
                ReglasGanaderas.despachoRetenido()
                        .evaluar(bovino).isPresent()
        );
    }

    @Test
    void despachoEnLimiteNoGeneraAlerta() {
        ConfiguracionGanadera.INSTANCIA
                .cambiarDiasMaximosDespachoRetenido(3);

        var bovino = datos(
                LocalDate.of(2026, 12, 1), 100, 100, 3);

        assertTrue(
                ReglasGanaderas.despachoRetenido()
                        .evaluar(bovino).isEmpty()
        );
    }



    @Test
    void motorNotificaATodosLosObservadores() {

        ConfiguracionGanadera.INSTANCIA
                .cambiarPorcentajeCaidaProduccion(20);

        MotorAlertas motor = new MotorAlertas();

        motor.agregarRegla(
                ReglasGanaderas.caidaProduccion()
        );

        java.util.List<Alerta> observador1 =
                new java.util.ArrayList<>();

        java.util.List<Alerta> observador2 =
                new java.util.ArrayList<>();

        motor.suscribir(observador1::add);
        motor.suscribir(observador2::add);

        DatosGanaderos bovino = datos(
                LocalDate.of(2026, 12, 1),
                100,
                70,
                0
        );

        int cantidad = motor.procesar(bovino);

        assertEquals(1, cantidad);
        assertEquals(1, observador1.size());
        assertEquals(1, observador2.size());

        assertEquals(
                TipoAlerta.CAIDA_PRODUCCION,
                observador1.get(0).tipo()
        );

        assertEquals(
                observador1.get(0),
                observador2.get(0)
        );
    }

}
