package upm.aplicacion.datos.repositorios;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.aplicacion.datos.modelos.Usuario;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class RepositorioUsuarioMapaTest {
    private RepositorioUsuario repositorioUsuario;

    @BeforeEach
    public void before() {
        AplicacionSeeder aplicacionSeeder = new AplicacionSeeder();
        aplicacionSeeder.seed();
        this.repositorioUsuario = aplicacionSeeder.getRepositorioUsuario();
    }

    @Test
    public void testCrearYBuscarPorId() {
        Optional<Usuario> usuario = this.repositorioUsuario.buscarPorId(1);
        assertTrue(usuario.isPresent());
        assertEquals("Manolo", usuario.get().getNombre());
    }

    @Test
    public void testBuscarPorMovilYBuscarPorNombre() {
        assertTrue(this.repositorioUsuario.buscarPorMovil(111111111).isPresent());
        assertFalse(this.repositorioUsuario.buscarPorMovil(234242422).isPresent());
        assertTrue(this.repositorioUsuario.buscarPorNombre("Manolo").isPresent());
        assertFalse(this.repositorioUsuario.buscarPorNombre("MANOLO").isPresent());
    }

    @Test
    public void testActualizar() {
        Usuario usuario = this.repositorioUsuario.buscarPorId(2).get();
        usuario.setContrasena("verde");
        this.repositorioUsuario.actualizar(usuario);

        Optional<Usuario> usuarioActualizado = this.repositorioUsuario.buscarPorId(2);
        assertTrue(usuarioActualizado.isPresent());
        assertEquals("verde", usuarioActualizado.get().getContrasena());
    }

    @Test
    public void testBorrarPorId() {
        Usuario usuario = new Usuario("Manolo", 45, 234242, "pacofiesta");
        this.repositorioUsuario.crear(usuario);
        this.repositorioUsuario.borrarPorId(usuario.getId());
        assertFalse(this.repositorioUsuario.buscarPorId(usuario.getId()).isPresent());
    }
}
