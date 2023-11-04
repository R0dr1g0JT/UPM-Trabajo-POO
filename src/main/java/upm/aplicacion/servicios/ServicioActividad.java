package upm.aplicacion.servicios;

import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.repositorios.RepositorioActividad;

public class ServicioActividad {
    private RepositorioActividad repositorioActividad;

    public ServicioActividad(RepositorioActividad repositorioActividad) {
        this.repositorioActividad = repositorioActividad;
    }

    public void crear(Actividad actividad) {
        this.repositorioActividad.crear(actividad);
    }
}
