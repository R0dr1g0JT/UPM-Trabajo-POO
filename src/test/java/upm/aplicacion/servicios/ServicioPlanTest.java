package upm.aplicacion.servicios;

import org.junit.jupiter.api.Test;
import upm.aplicacion.DependencyInjector;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioPlan;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ServicioPlanTest {
    private final ServicioPlan servicioPlan = DependencyInjector.getDependencyInjector().getServicioPlan();
    private final RepositorioUsuario repositorioUsuario = DependencyInjector.getDependencyInjector().getRepositorioUsuario();
    private final RepositorioPlan repositorioPlan = DependencyInjector.getDependencyInjector().getRepositorioPlan();

    @Test
    void testCrearYLeerYBorrar() {
        Usuario usuario = this.repositorioUsuario.leer(1).get();
        Plan plan = new Plan(usuario, "prueba", LocalDateTime.now().plusDays(5), "España", null);
        plan = this.servicioPlan.crear(plan);
        assertEquals(6, plan.getId());

        this.servicioPlan.borrarPorId(6, 1);
        assertEquals(5, this.repositorioPlan.verTodo().size());

    }

    @Test
    void testVerPlanesDisponibles() {
        assertEquals(3, this.servicioPlan.verPlanesDisponibles().size());
    }

    @Test
    void testUnirsePlanYAbandonarPlan() {
        Plan plan = this.servicioPlan.unirsePlan(1, 2);
        assertEquals(1, plan.getParticipantes().size());

        plan = this.servicioPlan.abandonarPlan(1, this.repositorioUsuario.buscarPorNombre("Juan").get().getId());
        assertEquals(0, plan.getParticipantes().size());
    }

    @Test
    void testAnadirActividadYEliminarActividad() {
        assertEquals(2, this.repositorioPlan.leer(1).get().getActividades().size());
        Plan plan = this.servicioPlan.anadirActividad(1, 6, 1);
        assertEquals(3, plan.getActividades().size());
        plan = this.servicioPlan.eliminarActividad(1, 6, 1);
        assertEquals(2, plan.getActividades().size());
    }

    @Test
    void testConsultarCoste() {
        assertEquals(35.125f, this.servicioPlan.consultarCoste(2, this.repositorioUsuario.leer(1).get().getId()));
    }

    @Test
    void testConsultarTiempoTotalEnMinutos() {
        assertEquals(370, this.servicioPlan.consultarTiempoTotalEnMinutos(4));
    }

}
