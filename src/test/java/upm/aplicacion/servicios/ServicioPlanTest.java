package upm.aplicacion.servicios;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.AplicacionSeeder;
import upm.aplicacion.datos.repositorios.RepositorioPlan;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class ServicioPlanTest {
    private ServicioPlan servicioPlan;
    private RepositorioUsuario repositorioUsuario;
    private RepositorioPlan repositorioPlan;


    @BeforeEach
    public void before() {
        AplicacionSeeder aplicacionSeeder = new AplicacionSeeder();
        aplicacionSeeder.seed();
        this.repositorioUsuario = aplicacionSeeder.getRepositorioUsuario();
        this.repositorioPlan = aplicacionSeeder.getRepositorioPlan();
        this.servicioPlan = new ServicioPlan(this.repositorioPlan, this.repositorioUsuario, aplicacionSeeder.getRepositorioActividad());
    }

    @Test
    public void testCrearYLeer() {
        Usuario usuario = new Usuario("Pedro", 45, 12341, "pedro");
        Plan plan = new Plan(usuario, "prueba", LocalDateTime.now(), "España");
        this.servicioPlan.crear(plan);
        assertEquals(null, this.servicioPlan.leer(6).getAforo());
    }

    @Test
    public void testBorrarPorId() {
        assertEquals(5,this.repositorioPlan.verTodo().size());
        this.servicioPlan.borrarPorId(1, this.servicioPlan.leer(1).getDueno().getId());
        assertEquals(4,this.repositorioPlan.verTodo().size());
    }

    @Test
    public void testVerPlanesDisponibles(){
        assertEquals(3,this.servicioPlan.verPlanesDisponibles().size());
    }

    @Test
    public void testUnirsePlanYAbandonarPlan() {
        this.servicioPlan.unirsePlan(1, this.repositorioUsuario.buscarPorNombre("Juan").get().getId());
        assertEquals(1, this.servicioPlan.leer(1).getParticipantes().size());

        this.servicioPlan.abandonarPlan(1, this.repositorioUsuario.buscarPorNombre("Juan").get().getId());
        assertEquals(0, this.servicioPlan.leer(1).getParticipantes().size());
    }

    @Test
    public void testAnadirActividad(){
        assertEquals(2, this.repositorioPlan.leer(1).get().getActividades().size());
        this.servicioPlan.anadirActividad(1,3,1);
        assertEquals(3,this.repositorioPlan.leer(1).get().getActividades().size());
    }

    @Test
    public void testConsultarCoste() {
        assertEquals(35.125f, this.servicioPlan.consultarCoste(2, this.repositorioUsuario.leer(1).get().getId()));
    }

    @Test
    public void testConsultarTiempoTotalEnMinutos() {
        assertEquals(370, this.servicioPlan.consultarTiempoTotalEnMinutos(4));
    }

}
