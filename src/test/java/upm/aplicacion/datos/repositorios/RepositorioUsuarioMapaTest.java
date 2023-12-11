package upm.aplicacion.datos.repositorios;

import org.junit.jupiter.api.Test;
import upm.aplicacion.DependencyInjector;
import upm.aplicacion.datos.modelos.Usuario;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class RepositorioUsuarioMapaTest {
    private final RepositorioUsuario repositorioUsuario = DependencyInjector.getDependencyInjector().getRepositorioUsuario();

    @Test
    void testCrearYLeer() {
        Optional<Usuario> usuario = this.repositorioUsuario.leer(1);
        assertTrue(usuario.isPresent());
        assertEquals("Manolo", usuario.get().getNombre());
    }

    @Test
    void testBuscarPorMovilYBuscarPorNombre() {
        assertTrue(this.repositorioUsuario.buscarPorMovil(111111111).isPresent());
        assertFalse(this.repositorioUsuario.buscarPorMovil(234242422).isPresent());
        assertTrue(this.repositorioUsuario.buscarPorNombre("Manolo").isPresent());
        assertFalse(this.repositorioUsuario.buscarPorNombre("MANOLO").isPresent());
    }

    @Test
    void testActualizar() {
        Usuario usuario = this.repositorioUsuario.leer(2).get();
        assertEquals("juan", usuario.getContrasena());

        Usuario usuarioActualizado = new Usuario(usuario.getNombre(), usuario.getEdad(), usuario.getMovil(), "verde");
        usuarioActualizado.setId(usuario.getId());

        this.repositorioUsuario.actualizar(usuarioActualizado);
        assertEquals("verde", this.repositorioUsuario.leer(2).get().getContrasena());
        this.repositorioUsuario.actualizar(usuario);
    }

    @Test
    void testBorrarPorId() {
        Usuario usuario = new Usuario("Manolo", 45, 234242, "pacofiesta");
        this.repositorioUsuario.crear(usuario);
        this.repositorioUsuario.borrarPorId(usuario.getId());
        assertFalse(this.repositorioUsuario.leer(usuario.getId()).isPresent());
    }
}
