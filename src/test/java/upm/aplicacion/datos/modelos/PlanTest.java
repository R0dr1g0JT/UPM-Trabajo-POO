package upm.aplicacion.datos.modelos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlanTest {
    private Plan plan;
    private Usuario usuario;

    @BeforeEach
    public void before() {
        this.usuario = new Usuario("Juan", 15, 131313, "juanito");
        this.plan = new Plan(this.usuario, "Plan", LocalDateTime.now(), "madrid", 456);
        this.plan.anadirActividad(new Cine("Avengers", "La peli End Game", 180, 12.5f));
        this.plan.anadirActividad(new Teatro("El Rey Leon", "Hakuna matata", 60, 30f));
        this.plan.anadirActividad(new Generica("Ir en canoa", "Alquilar unas canoas", 10, 5.5f));
        this.plan.unirseParticipante(this.usuario);
    }

    @Test
    public void testCalcularTiempoTotalEnMinutos() {
        assertEquals(310, this.plan.calcularTiempoTotalEnMinutos());
    }

    @Test
    public void testCalcularCosteTotal() {
        assertEquals(26.75f, this.plan.calcularCosteTotal(this.usuario.getEdad()));
    }
}
