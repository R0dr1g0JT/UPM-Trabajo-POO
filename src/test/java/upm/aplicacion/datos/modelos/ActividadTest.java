package upm.aplicacion.datos.modelos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ActividadTest {
    private Actividad cine;
    private Actividad teatro;
    private Actividad generica;

    @BeforeEach
    public void before() {
        this.cine = new Cine("Avengers", "La peli End Game", 180, 12.5f);
        this.teatro = new Teatro("Blancanieves", "Es blanca como la nieve", 30, 40.25f, 3);
        this.generica = new Generica("Ir en canoa", "Alquilar unas canoas", 10, 5.5f);
    }

    @Test
    public void testComprobarPrecioConDescueto() {
        assertEquals(6.25f, this.cine.comprobarPrecioConDescuento(21));
        assertEquals(12.5f, this.cine.comprobarPrecioConDescuento(50));

        assertEquals(20.125f, this.teatro.comprobarPrecioConDescuento(25));
        assertEquals(40.25f, this.teatro.comprobarPrecioConDescuento(50));
        assertEquals(12.075f, this.teatro.comprobarPrecioConDescuento(65), 0.0001);

        assertEquals(5.5f, this.generica.comprobarPrecioConDescuento(20));
        assertEquals(5.5f, this.generica.comprobarPrecioConDescuento(65));

    }
}
