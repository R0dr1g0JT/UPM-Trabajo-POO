package upm.aplicacion.servicios;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.modelos.Cine;
import upm.aplicacion.datos.repositorios.AplicacionSeeder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ServicioActividadTest {
    private ServicioActividad servicioActividad;

    @BeforeEach
    public void before() {
        AplicacionSeeder aplicacionSeeder = new AplicacionSeeder();
        aplicacionSeeder.seed();
        this.servicioActividad = new ServicioActividad(aplicacionSeeder.getRepositorioActividad());
    }

    @Test
    public void testCrearYLeer() {
        Actividad actividad = new Cine("caca", "prueba", 10, 7.5f);
        this.servicioActividad.crear(actividad);
        assertTrue(this.servicioActividad.leer(6).isPresent());
        assertEquals(10, this.servicioActividad.leer(6).get().getDuracion());
    }

    @Test
    public void testBuscarActividadesMayoresQueAforoYCoste(){
        assertEquals(2,this.servicioActividad.buscarActividadesMayoresQueAforoYCoste(4,13f).size());
    }

    @Test
    public void testCalcularCosteMedioTodasActividades(){
        assertEquals(20.65f,this.servicioActividad.calcularCosteMedioTodasActividades());
    }
}
