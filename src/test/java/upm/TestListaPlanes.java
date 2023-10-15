package upm;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestListaPlanes {
    private ListaPlanes listaPlanes;
    private Plan plan;
    private Usuario manolo;
    private Usuario juan;

    @BeforeEach
    void Before() {
        listaPlanes = new ListaPlanes();
        manolo = new Usuario("Manolo", 15, 3453, "Mano");
        juan = new Usuario("Juan", 45, 3656, "Juanillo");
        plan = new Plan(manolo, "Buen plan", LocalDate.now(), LocalDateTime.now(), "Madrid", 100);
        this.manolo.login("Manolo", "Mano");
        this.juan.login("Juan", "Juanillo");
    }

    @Test
    void testanadirPlan() {
        this.listaPlanes.anadirPlan(plan, juan);
        assertEquals(true, listaPlanes.getLista().isEmpty());
        this.listaPlanes.anadirPlan(plan, manolo);
        assertEquals(false, listaPlanes.getLista().isEmpty());
    }

    @Test
    void testEliminarPlan() {
        this.listaPlanes.anadirPlan(plan, manolo);
        this.listaPlanes.eliminarPlan(plan, juan);
        assertEquals(false, listaPlanes.getLista().isEmpty());
        this.listaPlanes.eliminarPlan(plan, manolo);
        assertEquals(true, listaPlanes.getLista().isEmpty());
    }
}
