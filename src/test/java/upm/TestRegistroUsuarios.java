package upm;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestRegistroUsuarios {
    private RegistroUsuarios registroUsuarios;
    private Usuario laura;

    @BeforeEach
    void Before() {
        registroUsuarios = new RegistroUsuarios();
        laura = new Usuario("Laura", 24, 657444, "Patata");

    }

    @Test
    void testAnadirUsuarioAlRegistro() {
        this.registroUsuarios.anadirUsuarioAlRegistro(this.laura);
        this.registroUsuarios.anadirUsuarioAlRegistro(new Usuario("Laura", 26, 353, "Pringles"));
        assertEquals(true, registroUsuarios.getRegistro().contains(laura));
        assertEquals(false, registroUsuarios.getRegistro().contains(new Usuario("Laura", 26, 353, "Pringles")));
    }

    @Test
    void testIniciarSesion() {
        this.registroUsuarios.anadirUsuarioAlRegistro(this.laura);
        this.registroUsuarios.iniciarSesion("Laura", "Castor");
        assertEquals(false, laura.isLogin());
        this.registroUsuarios.iniciarSesion("Lauro", "Patata");
        assertEquals(false, laura.isLogin());
        this.registroUsuarios.iniciarSesion("Laura", "Patata");
        assertEquals(true, laura.isLogin());
    }

    @Test
    void testAbandonarSesion() {
        this.registroUsuarios.anadirUsuarioAlRegistro(this.laura);
        this.registroUsuarios.iniciarSesion("Laura", "Castor");
        this.registroUsuarios.abandonarSesion(this.laura);
        assertEquals(false, laura.isLogin());
    }
}
