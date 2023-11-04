package upm.aplicacion.datos.repositorios.repositorios_lista;

import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.repositorios.RepositorioActividad;

import java.util.List;

public class RepositorioActividadLista extends RepositorioGenericoLista<Actividad> implements RepositorioActividad {
    @Override
    public List<Plan> verPlanesPertenecientes(Actividad actividad) {
        return actividad.getListaPlanes();
    }
}
