package upm.aplicacion.datos.modelos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.aplicacion.datos.repositorios.AplicacionSeeder;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ActividadTest {
    private Actividad cine;
    private Actividad teatro;
    private Actividad generica;

    @BeforeEach
    public void before() {
        AplicacionSeeder aplicacionSeeder = new AplicacionSeeder();
        aplicacionSeeder.seed();
        this.cine = aplicacionSeeder.getRepositorioActividad().leer(1).get();
        this.teatro = aplicacionSeeder.getRepositorioActividad().leer(4).get();
        this.generica = aplicacionSeeder.getRepositorioActividad().leer(5).get();
    }

    @Test
    public void testComprobarPrecioConDescueto() {
        assertEquals(6.25f, this.cine.calcularPrecioConDescuento(21));
        assertEquals(12.5f, this.cine.calcularPrecioConDescuento(50));

        assertEquals(20.125f, this.teatro.calcularPrecioConDescuento(25));
        assertEquals(40.25f, this.teatro.calcularPrecioConDescuento(50));
        assertEquals(12.075f, this.teatro.calcularPrecioConDescuento(65), 0.0001);

        assertEquals(5.5f, this.generica.calcularPrecioConDescuento(20));
        assertEquals(5.5f, this.generica.calcularPrecioConDescuento(65));

    }
}
