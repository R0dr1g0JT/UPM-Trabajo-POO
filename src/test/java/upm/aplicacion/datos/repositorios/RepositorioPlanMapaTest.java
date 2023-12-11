package upm.aplicacion.datos.repositorios;

import org.junit.jupiter.api.Test;
import upm.aplicacion.DependencyInjector;
import upm.aplicacion.datos.modelos.Plan;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class RepositorioPlanMapaTest {
    private final RepositorioPlan repositorioPlan = DependencyInjector.getDependencyInjector().getRepositorioPlan();

    @Test
    void testCrearYLeer() {
        Optional<Plan> plan = this.repositorioPlan.leer(1);
        assertTrue(plan.isPresent());
        assertEquals("Todo Cine", this.repositorioPlan.leer(1).get().getNombre());
    }

    @Test
    void testActualizar() {
        Plan plan = this.repositorioPlan.leer(1).get();
        assertEquals("Nassica (Getafe)", plan.getLugar());

        Plan planActualizado = new Plan(plan.getDueno(), plan.getNombre(), plan.getFechaHora(), "China", plan.getAforo());
        planActualizado.setId(plan.getId());

        this.repositorioPlan.actualizar(planActualizado);
        assertEquals("China", this.repositorioPlan.leer(1).get().getLugar());
        this.repositorioPlan.actualizar(plan);
    }

    @Test
    void testBorrarPorId() {
        Plan plan = new Plan(this.repositorioPlan.leer(1).get().getDueno(), "Caca", LocalDateTime.now(), "Vicálvaro", null);
        this.repositorioPlan.crear(plan);
        this.repositorioPlan.borrarPorId(plan.getId());
        assertFalse(this.repositorioPlan.leer(plan.getId()).isPresent());
    }

    @Test
    void testVerPlanesSubscritos() {
        assertEquals(2, this.repositorioPlan.verPlanesSubscritos(this.repositorioPlan.leer(1).get().getDueno().getId()).size());
    }

    @Test
    void testVerPlanesDisponibles() {
        assertEquals(3, this.repositorioPlan.verPlanesDisponibles().size());
    }

}
