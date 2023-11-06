package upm.aplicacion.datos.repositorios;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.aplicacion.datos.modelos.Plan;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class RepositorioPlanMapaTest {
    private RepositorioPlan repositorioPlan;

    @BeforeEach
    public void before() {
        AplicacionSeeder aplicacionSeeder = new AplicacionSeeder();
        aplicacionSeeder.seed();
        this.repositorioPlan = aplicacionSeeder.getRepositorioPlan();
    }

    @Test
    public void testCrearYBuscarPorId() {
        Optional<Plan> plan = this.repositorioPlan.buscarPorId(1);
        assertTrue(plan.isPresent());
        assertEquals("Todo Cine", this.repositorioPlan.buscarPorId(1).get().getNombre());
    }

    @Test
    public void testActualizar() {
        Plan plan = this.repositorioPlan.buscarPorId(1).get();
        plan.anadirActividad(this.repositorioPlan.buscarPorId(2).get().getActividades().get(0));
        this.repositorioPlan.actualizar(plan);

        Optional<Plan> planActualizado = this.repositorioPlan.buscarPorId(1);
        assertTrue(planActualizado.isPresent());
        assertEquals(3, plan.getActividades().size());
    }

    @Test
    public void testBorrarPorId() {
        Plan plan = new Plan(this.repositorioPlan.buscarPorId(1).get().getDueno(), "Caca", LocalDateTime.now(), "Vicálvaro");
        this.repositorioPlan.crear(plan);
        this.repositorioPlan.borrarPorId(plan.getId());
        assertFalse(this.repositorioPlan.buscarPorId(plan.getId()).isPresent());
    }

    @Test
    public void testVerPlanesSubscritos() {
        assertEquals(2, this.repositorioPlan.verPlanesSubscritos(this.repositorioPlan.buscarPorId(1).get().getDueno()).size());
    }

    @Test
    public void testVerPlanesDisponibles() {
        assertEquals(3, this.repositorioPlan.verPlanesDisponibles().size());
    }

}
