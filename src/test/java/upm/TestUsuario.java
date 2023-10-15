package upm;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestUsuario {
    private Usuario manolo;

    @BeforeEach
    void Before() {
        manolo = new Usuario("Manolo", 3, 911, "13");
    }

    @Test
    void testComprobarEdad() {
        assertEquals(14, manolo.getEdad());
        assertEquals(14, new Usuario("Juan", 101, 3453, "345").getEdad());
    }

    @Test
    void testComprobarContrasena() {
        assertEquals("000", manolo.getContrasena());
    }

    @Test
    void testLogin() {
        this.manolo.login("Manuel", "13");
        assertEquals(false, manolo.isLogin());
        this.manolo.login("Manolo", "000");
        assertEquals(true, manolo.isLogin());
    }

    @Test
    void testLogout() {
        this.manolo.login("Manolo", "000");
        this.manolo.logout();
        assertEquals(false, manolo.isLogin());
    }
}
