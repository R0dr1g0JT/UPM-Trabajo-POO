package upm.aplicacion.servicios;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.AplicacionSeeder;
import upm.aplicacion.datos.repositorios.RepositorioPlan;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;

import static org.junit.jupiter.api.Assertions.*;

public class ServicioUsuarioTest {
    private ServicioUsuario servicioUsuario;
    private RepositorioUsuario repositorioUsuario;
    private RepositorioPlan repositorioPlan;

    @BeforeEach
    public void before() {
        AplicacionSeeder aplicacionSeeder = new AplicacionSeeder();
        aplicacionSeeder.seed();
        this.repositorioPlan = aplicacionSeeder.getRepositorioPlan();
        this.repositorioUsuario = aplicacionSeeder.getRepositorioUsuario();
        this.servicioUsuario = new ServicioUsuario(this.repositorioUsuario,this.repositorioPlan);
    }

    @Test
    public void testCrear() {
        servicioUsuario.crear(new Usuario("Josefa", 45, 24237645, "asfasfd"));
        assertTrue(this.repositorioUsuario.leer(6).isPresent());
        assertEquals("Josefa", this.repositorioUsuario.leer(6).get().getNombre());
    }

    @Test
    public void testActualizar() {
        Usuario usuario = this.repositorioUsuario.leer(1).get();
        usuario.setContrasena("verde");
        this.servicioUsuario.actualizar(usuario);
        assertEquals("verde", this.repositorioUsuario.leer(1).get().getContrasena());
    }

    @Test
    public void testBorrarPorId() {
        this.servicioUsuario.borrarPorId(1, "manolo");
    }

    @Test
    public void testBuscarUsuariosEnPlanesMayoresADuracionYNumActividades(){
        assertEquals(1,this.servicioUsuario.buscarUsuariosEnPlanesMayoresADuracionYNumActividades(330,1).size());
    }
}

