package upm.aplicacion.datos.repositorios;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.modelos.Generica;
import upm.aplicacion.datos.modelos.Usuario;


import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


public class RepositorioActividadMapaTest {
    private RepositorioActividad repositorioActividad;

    @BeforeEach
    public  void before(){
        AplicacionSeeder aplicacionSeeder = new AplicacionSeeder();
        aplicacionSeeder.seed();
        this.repositorioActividad = aplicacionSeeder.getRepositorioActividad();
    }

    @Test
    public void testCrearYBuscarPorId(){
        Optional<Actividad> actividad= this.repositorioActividad.buscarPorId(1);
        assertTrue(actividad.isPresent());
        assertEquals("Avengers",actividad.get().getNombre());
        assertEquals(Integer.MAX_VALUE,actividad.get().getAforo());
        assertEquals("CINE",actividad.get().getTIPO());
    }

    @Test
    public void borrarPorId(){
        Actividad actividad = new Generica("Caca","De la vaca",30,4.5f);
        this.repositorioActividad.crear(actividad);
        this.repositorioActividad.borrarPorId(actividad.getId());
        assertFalse(this.repositorioActividad.buscarPorId(actividad.getId()).isPresent());
    }
}
