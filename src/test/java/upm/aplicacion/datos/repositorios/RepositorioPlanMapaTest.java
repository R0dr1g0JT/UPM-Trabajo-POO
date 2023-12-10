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
    public void testCrearYLeer() {
        Optional<Plan> plan = this.repositorioPlan.leer(1);
        assertTrue(plan.isPresent());
        assertEquals("Todo Cine", this.repositorioPlan.leer(1).get().getNombre());
    }

    @Test
    public void testActualizar() {
        Plan plan = this.repositorioPlan.leer(1).get();
        plan.anadirActividad(this.repositorioPlan.leer(2).get().getActividades().get(0));
        this.repositorioPlan.actualizar(plan);

        Optional<Plan> planActualizado = this.repositorioPlan.leer(1);
        assertTrue(planActualizado.isPresent());
        assertEquals(3, plan.getActividades().size());
    }

    @Test
    public void testBorrarPorId() {
        Plan plan = new Plan(this.repositorioPlan.leer(1).get().getDueno(), "Caca", LocalDateTime.now(), "Vicálvaro");
        this.repositorioPlan.crear(plan);
        this.repositorioPlan.borrarPorId(plan.getId());
        assertFalse(this.repositorioPlan.leer(plan.getId()).isPresent());
    }

    @Test
    public void testVerPlanesSubscritos() {
        assertEquals(2, this.repositorioPlan.verPlanesSubscritos(this.repositorioPlan.leer(1).get().getDueno().getId()).size());
    }

    @Test
    public void testVerPlanesDisponibles() {
        assertEquals(3, this.repositorioPlan.verPlanesDisponibles().size());
    }

}
