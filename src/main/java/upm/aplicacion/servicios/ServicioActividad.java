package upm.aplicacion.servicios;

import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.repositorios.RepositorioActividad;

import java.util.Optional;

public class ServicioActividad {
    private RepositorioActividad repositorioActividad;

    public ServicioActividad(RepositorioActividad repositorioActividad) {
        this.repositorioActividad = repositorioActividad;
    }

    public Actividad crear(Actividad actividad) {
        return this.repositorioActividad.crear(actividad);
    }

    public Optional<Actividad> leer(Integer idActividad) {
        return this.repositorioActividad.leer(idActividad);
    }
}
