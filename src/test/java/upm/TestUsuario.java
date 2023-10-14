package upm;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestUsuario {
    private Usuario uno;

    @BeforeEach
    void Before() {
        uno = new Usuario("Manolo", 3, 911, "13");
    }

    @Test
    void testComprobarEdad() {
        assertEquals(14, uno.getEdad());
    }

    @Test
    void testComprobarContrasena() {
        assertEquals("000", uno.getContrasena());
    }
}
