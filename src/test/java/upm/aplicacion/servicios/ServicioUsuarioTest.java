package upm.aplicacion.servicios;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.AplicacionSeeder;

import static org.junit.jupiter.api.Assertions.*;

public class ServicioUsuarioTest {
    private ServicioUsuario servicioUsuario;

    @BeforeEach
    public void before() {
        AplicacionSeeder aplicacionSeeder = new AplicacionSeeder();
        aplicacionSeeder.seed();
        this.servicioUsuario = new ServicioUsuario(aplicacionSeeder.getRepositorioUsuario());
    }

    @Test
    public void testCrearYBuscarPorId() {
        servicioUsuario.crear(new Usuario("Josefa", 45, 24237645, "asfasfd"));
        assertTrue(this.servicioUsuario.buscarPorId(6).isPresent());
        assertEquals("Josefa", this.servicioUsuario.buscarPorId(6).get().getNombre());
    }

    @Test
    public void testBuscarPorMovilYBuscarPorNombre() {
        assertEquals("Manolo", this.servicioUsuario.buscarPorMovil(111111111).get().getNombre());
        assertEquals("Manolo", this.servicioUsuario.buscarPorNombre("Manolo").get().getNombre());
    }

    @Test
    public void testActualizar() {
        Usuario usuario = this.servicioUsuario.buscarPorNombre("Manolo").get();
        usuario.setContrasena("verde");
        this.servicioUsuario.actualizar(usuario);
        assertEquals("verde", this.servicioUsuario.buscarPorNombre("Manolo").get().getContrasena());
    }

    @Test
    public void testBorrarPorId() {
        this.servicioUsuario.borrarPorId(1, "manolo");
        assertFalse(this.servicioUsuario.buscarPorNombre("Manolo").isPresent());
    }
}
