package upm.aplicacion.servicios;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.AplicacionSeeder;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class ServicioPlanTest {
    private ServicioPlan servicioPlan;
    private RepositorioUsuario repositorioUsuario;


    @BeforeEach
    public void before() {
        AplicacionSeeder aplicacionSeeder = new AplicacionSeeder();
        aplicacionSeeder.seed();
        this.repositorioUsuario = aplicacionSeeder.getRepositorioUsuario();
        this.servicioPlan = new ServicioPlan(aplicacionSeeder.getRepositorioPlan(), this.repositorioUsuario);
    }

    @Test
    public void testCrearYLeer() {
        Usuario usuario = new Usuario("Pedro", 45, 12341, "pedro");
        Plan plan = new Plan(usuario, "prueba", LocalDateTime.now(), "España");
        this.servicioPlan.crear(plan);
        assertTrue(this.servicioPlan.leer(6).isPresent());
        assertEquals(null, this.servicioPlan.leer(6).get().getAforo());
    }

    @Test
    public void testActualizar() {
        Plan plan = this.servicioPlan.leer(1).get();
        plan.setLugar("Luna");
        this.servicioPlan.actualizar(plan, this.servicioPlan.leer(1).get().getDueno());
        assertEquals("Luna", this.servicioPlan.leer(1).get().getLugar());
    }

    @Test
    public void testBorrarPorId() {
        this.servicioPlan.borrarPorId(1, this.servicioPlan.leer(1).get().getDueno());
        assertFalse(this.servicioPlan.leer(1).isPresent());
    }

    @Test
    public void testUnirsePlanYAbandonarPlan() {
        this.servicioPlan.unirsePlan(1, this.repositorioUsuario.buscarPorNombre("Juan").get());
        assertEquals(1, this.servicioPlan.leer(1).get().getParticipantes().size());

        this.servicioPlan.abandonarPlan(1, this.repositorioUsuario.buscarPorNombre("Juan").get());
        assertEquals(0, this.servicioPlan.leer(1).get().getParticipantes().size());
    }

    @Test
    public void testConsultarCoste() {
        assertEquals(35.125f, this.servicioPlan.consultarCoste(2, this.repositorioUsuario.leer(1).get()));
    }

    @Test
    public void testConsultarTiempoTotalEnMinutos() {
        assertEquals(370, this.servicioPlan.consultarTiempoTotalEnMinutos(4));
    }

}
