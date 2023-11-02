package upm.aplicacion.datos.repositorios;

import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.modelos.Plan;

import java.util.List;

public interface RepositorioActividad extends RepositorioGenerico<Actividad>  {
    List<Plan> verPlanesPertenecientes(Actividad actividad);

}
