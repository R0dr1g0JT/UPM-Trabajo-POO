package upm.aplicacion.datos.modelos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.aplicacion.datos.repositorios.AplicacionSeeder;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlanTest {
    private Plan plan;
    private Usuario usuario;

    @BeforeEach
    public void before() {
        AplicacionSeeder aplicacionSeeder = new AplicacionSeeder();
        aplicacionSeeder.seed();

        this.usuario = aplicacionSeeder.getRepositorioUsuario().leer(1).get();
        this.plan = aplicacionSeeder.getRepositorioPlan().leer(1).get();
    }

    @Test
    public void testCalcularTiempoTotalEnMinutos() {
        assertEquals(340, this.plan.calcularTiempoTotalEnMinutos());
    }

    @Test
    public void testCalcularCosteTotal() {
        assertEquals(13.75f, this.plan.calcularCosteTotal(this.usuario.getEdad()));
    }
}
