package upm;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestActividad {
    private Actividad nada;
    private Actividad teatro;
    private Actividad cine;
    private Actividad generica;

    @BeforeEach
    void Before() {
        nada = new Actividad("nada", "Matrix", "Ver en Madrid Cinesa la pelicula matrix", -120, -10f);
        teatro = new Actividad("TEATRO", "Barrio sesamo", "Hay muppets", 60, 15f);
        cine = new Actividad("CINE", "Avengers: End Game", "De forma pirata se vera", 180, 30f);
        generica = new Actividad("GENERICA", "General", "actividad general", 5, 100f);
    }

    @Test
    void testComprobarNegativo() {
        assertEquals(120, nada.getDuracion());
        assertEquals(10, nada.getCoste());
    }

    @Test
    void testComprobarTipo() {
        assertEquals("ERROR_DE_TIPO", nada.getTipo());
        assertEquals("TEATRO", teatro.getTipo());
    }

    @Test
    void testComprobarPrecioConDescuento() {
        assertEquals(7.5f, teatro.comprobarPrecioConDescuento(20));
        assertEquals(4.5f, teatro.comprobarPrecioConDescuento(65));
        assertEquals(15f, teatro.comprobarPrecioConDescuento(40));
        assertEquals(15f, cine.comprobarPrecioConDescuento(21));
        assertEquals(30f, cine.comprobarPrecioConDescuento(33));
        assertEquals(100f, generica.comprobarPrecioConDescuento(40));
    }
}
