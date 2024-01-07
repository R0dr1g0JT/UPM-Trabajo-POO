package upm.aplicacion.servicios;

import org.junit.jupiter.api.Test;
import upm.aplicacion.DependencyInjector;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ServicioUsuarioTest {
    private final ServicioUsuario servicioUsuario = DependencyInjector.getDependencyInjector().getServicioUsuario();
    private final RepositorioUsuario repositorioUsuario = DependencyInjector.getDependencyInjector().getRepositorioUsuario();

    @Test
    void testCrear() {
        this.servicioUsuario.crear(Usuario.builder().nombre("Josefa").edad(45).movil(24237645).contrasena("asfasfd").build());
        assertEquals("Josefa", this.repositorioUsuario.buscarPorNombre("Josefa").get().getNombre());
    }

    @Test
    void testBuscarUsuariosEnPlanesMayoresADuracionYNumActividades() {
        assertEquals(1, this.servicioUsuario.buscarUsuariosEnPlanesMayoresADuracionYNumActividades(330, 1).size());
    }
}

