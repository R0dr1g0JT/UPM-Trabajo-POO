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
    void testLogin() {
        this.registroUsuarios.anadirUsuarioAlRegistro(this.laura);
        this.registroUsuarios.login("Laura", "Castor");
        assertEquals(false, laura.isLogin());
        this.registroUsuarios.login("Lauro", "Patata");
        assertEquals(false, laura.isLogin());
        this.registroUsuarios.login("Laura", "Patata");
        assertEquals(true, laura.isLogin());
    }

    @Test
    void testLogout() {
        this.registroUsuarios.anadirUsuarioAlRegistro(this.laura);
        this.registroUsuarios.login("Laura", "Castor");
        this.registroUsuarios.logout(this.laura);
        assertEquals(false, laura.isLogin());
    }
}
