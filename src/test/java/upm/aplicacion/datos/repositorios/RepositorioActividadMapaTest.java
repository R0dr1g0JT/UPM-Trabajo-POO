package upm.aplicacion.datos.repositorios;

import org.junit.jupiter.api.Test;
import upm.aplicacion.DependencyInjector;
import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.modelos.Generica;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


public class RepositorioActividadMapaTest {
    private final RepositorioActividad repositorioActividad = DependencyInjector.getDependencyInjector().getRepositorioActividad();

    @Test
    void testCrearYLeer() {
        Optional<Actividad> actividad = this.repositorioActividad.leer(1);
        assertTrue(actividad.isPresent());
        assertEquals("Avengers", actividad.get().getNombre());
        assertEquals(null, actividad.get().getAforo());
    }

    @Test
    void borrarPorId() {
        Actividad actividad = new Generica("Caca", "De la vaca", 30, 4.5f);
        this.repositorioActividad.crear(actividad);
        this.repositorioActividad.borrarPorId(actividad.getId());
        assertFalse(this.repositorioActividad.leer(actividad.getId()).isPresent());
    }
}
