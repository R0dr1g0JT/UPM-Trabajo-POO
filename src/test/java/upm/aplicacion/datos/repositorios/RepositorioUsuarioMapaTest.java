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

        Usuario usuarioActualizado = Usuario.builder().nombre(usuario.getNombre()).edad(usuario.getEdad())
                                                        .movil(usuario.getMovil()).contrasena("verde").build();
        usuarioActualizado.setId(usuario.getId());

        this.repositorioUsuario.actualizar(usuarioActualizado);
        assertEquals("verde", this.repositorioUsuario.leer(2).get().getContrasena());
        this.repositorioUsuario.actualizar(usuario);
    }

    @Test
    void testBorrarPorId() {
        Usuario usuario = Usuario.builder().nombre("Manolo").edad(45).movil(234242).contrasena("pacofiesta").build();
        this.repositorioUsuario.crear(usuario);
        this.repositorioUsuario.borrarPorId(usuario.getId());
        assertFalse(this.repositorioUsuario.leer(usuario.getId()).isPresent());
    }
}
