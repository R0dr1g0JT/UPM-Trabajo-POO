package upm.aplicacion.datos.repositorios;

import upm.aplicacion.datos.modelos.Plan;

import java.util.List;

public interface RepositorioPlan extends RepositorioGenerico<Plan> {
    List<Plan> verPlanesSubscritos(Integer idUsuario);

    List<Plan> verPlanesDisponibles();
}
