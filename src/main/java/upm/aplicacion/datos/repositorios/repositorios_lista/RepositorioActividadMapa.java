package upm.aplicacion.datos.repositorios.repositorios_lista;

import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.repositorios.RepositorioActividad;

public class RepositorioActividadMapa extends RepositorioGenericoMapa<Actividad> implements RepositorioActividad {
    @Override
    protected Integer getId(Actividad actividad) {
        return actividad.getId();
    }

    @Override
    protected void setId(Actividad actividad, Integer id) {
        actividad.setId(id);
    }
}
