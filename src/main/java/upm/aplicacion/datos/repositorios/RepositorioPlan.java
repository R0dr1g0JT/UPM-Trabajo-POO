package upm.aplicacion.datos.repositorios;

import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;

import java.util.List;

public interface RepositorioPlan extends RepositorioGenerico<Plan> {
    List<Plan> verPlanesSubscritos(Usuario usuario);

    List<Plan> verPlanesDisponibles();

    void unirsePlan(Plan plan, Usuario usuario);

    void abandonarPlan(Plan plan, Usuario usuario);

    void modificarPlan(Plan plan, Usuario usuario);

    void borrarPlan(Plan plan, Usuario usuario);

    void anadirActividad(Plan plan, Actividad actividad, Usuario usuario);

    float consultarCoste(Plan plan, Usuario usuario);

    int consultarTiempoTotal(Plan plan);


}
