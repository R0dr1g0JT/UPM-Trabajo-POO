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
    private RepositorioPlan repositorioPlan;

    @BeforeEach
    public void before() {
        AplicacionSeeder aplicacionSeeder = new AplicacionSeeder();
        aplicacionSeeder.seed();
        this.repositorioPlan = aplicacionSeeder.getRepositorioPlan();
        this.servicioUsuario = new ServicioUsuario(aplicacionSeeder.getRepositorioUsuario(),this.repositorioPlan);
    }

    @Test
    public void testCrearYLeer() {
        servicioUsuario.crear(new Usuario("Josefa", 45, 24237645, "asfasfd"));
        assertEquals("Josefa", this.servicioUsuario.leer(6).getNombre());
    }

    @Test
    public void testActualizar() {
        Usuario usuario = this.servicioUsuario.leer(1);
        usuario.setContrasena("verde");
        this.servicioUsuario.actualizar(usuario);
        assertEquals("verde", this.servicioUsuario.leer(1).getContrasena());
    }

    @Test
    public void testBuscarUsuariosEnPlanesMayoresADuracionYNumActividades(){
        assertEquals(1,this.servicioUsuario.buscarUsuariosEnPlanesMayoresADuracionYNumActividades(330,1).size());
    }
}

