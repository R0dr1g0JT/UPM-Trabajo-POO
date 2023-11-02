package upm.aplicacion.datos.repositorios;

import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;


import java.util.List;
import java.util.Optional;

public interface RepositorioPlan extends RepositorioGenerico<Plan>{
    List<Plan> verPlanesSubscritos(Usuario usuario);
    List<Plan> verPlanesDisponibles();
    void unirsePlan(Plan plan, Usuario usuario);
    void abandonarPlan(Plan plan, Usuario usuario);
    float consultarCoste(Plan plan, Usuario usuario);


}
