package upm;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestPlan {
    private Plan plan;
    private Usuario manolo;
    private Usuario juan;
    private Actividad cine;
    private Actividad generica;

    @BeforeEach
    void Before() {
        juan = new Usuario("Juan", 32, 34534, "3453");
        manolo = new Usuario("Manolo", 15, 911, "13");
        plan = new Plan(manolo, "Ir al campo", LocalDate.now(), LocalDateTime.now(), "Madrid", -65);
        cine = new Actividad("CINE", "Avengers: End Game", "De forma pirata se vera", 180, 60f);
        generica = new Actividad("GENERICA", "Jugar a la PS4", "Pachanga de fifa", 60, 5f);
        juan.setLogin(true);
        manolo.setLogin(true);
    }

    @Test
    void testComprobarNumNegativo() {
        assertEquals(65, plan.getAforo());
    }

    @Test
    void testAnadirActividad() {
        this.plan.anadirActividad(cine, juan);
        assertEquals(false, plan.getActividades().contains(cine));
        this.plan.anadirActividad(cine, manolo);
        assertEquals(true, plan.getActividades().contains(cine));
    }

    @Test
    void testUnirseComoParticipante() {
        this.plan.unirseComoParticipante(manolo);
        assertEquals(true, plan.getParticipantes().contains(manolo));
        this.plan.unirseComoParticipante(manolo);
        assertEquals(1, plan.getParticipantes().size());
    }

    @Test
    void testAbandonarComoParticipante() {
        this.plan.unirseComoParticipante(manolo);
        this.plan.abandonarComoParticipante(juan);
        assertEquals(false, plan.getParticipantes().isEmpty());
        this.plan.abandonarComoParticipante(manolo);
        assertEquals(true, plan.getParticipantes().isEmpty());
    }

    @Test
    void testCalcularTiempoTotal() {
        this.plan.anadirActividad(cine, manolo);
        this.plan.anadirActividad(generica, manolo);
        assertEquals(280, plan.calcularTiempoTotal());
    }

    @Test
    void testCalcularCosteTotal() {
        this.plan.anadirActividad(cine, manolo);
        this.plan.anadirActividad(generica, manolo);
        this.plan.unirseComoParticipante(manolo);
        this.plan.unirseComoParticipante(juan);
        assertEquals(35f, plan.calcularCosteTotal(manolo));
        assertEquals(65f, plan.calcularCosteTotal(juan));
    }
}
