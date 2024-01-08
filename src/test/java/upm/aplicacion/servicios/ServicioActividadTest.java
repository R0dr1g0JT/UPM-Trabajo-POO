package upm.aplicacion.servicios;

import org.junit.jupiter.api.Test;
import upm.aplicacion.DependencyInjector;
import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.modelos.Cine;
import upm.aplicacion.datos.repositorios.RepositorioActividad;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ServicioActividadTest {
    private final ServicioActividad servicioActividad = DependencyInjector.getDependencyInjector().getServicioActividad();
    private final RepositorioActividad repositorioActividad = DependencyInjector.getDependencyInjector().getRepositorioActividad();

    @Test
    void testCrearYLeer() {
        Actividad actividad = new Cine("caca", "prueba", 10, 7.5f);
        this.servicioActividad.crear(actividad);
        assertEquals(10, this.repositorioActividad.leer(7).get().getDuracion());
        this.repositorioActividad.borrarPorId(7);
    }

    @Test
    void testBuscarActividadesMayoresQueAforoYCoste() {
        assertEquals(2, this.servicioActividad.buscarActividadesMayoresQueAforoYCoste(4, 13f).size());
    }

    @Test
    void testCalcularCosteMedioTodasActividades() {
        assertEquals(17.20f, this.servicioActividad.calcularCosteMedioTodasActividades(), 00.01);
    }
}
