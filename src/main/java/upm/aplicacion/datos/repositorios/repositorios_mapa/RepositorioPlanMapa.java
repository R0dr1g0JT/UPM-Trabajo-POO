package upm.aplicacion.datos.repositorios.repositorios_mapa;

import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioPlan;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RepositorioPlanMapa extends RepositorioGenericoMapa<Plan> implements RepositorioPlan {

    @Override
    public List<Plan> verPlanesSubscritos(Integer idUsuario) {
        List<Plan> planesSubscritos = new ArrayList<>();
        for (Plan plan : this.verTodo()) {
            for (Usuario usuario : plan.getParticipantes())
                if (usuario.getId().equals(idUsuario)) {
                    planesSubscritos.add(plan);
                }
        }
        return planesSubscritos;
    }

    @Override
    public List<Plan> verPlanesDisponibles() {
        List<Plan> planesDisponibles = new ArrayList<>();
        LocalDateTime fechaActual = LocalDateTime.now();
        for (Plan plan : this.verTodo()) {
            if (plan.getFechaHora().isAfter(fechaActual)) {
                planesDisponibles.add(plan);
            }
        }
        return planesDisponibles;

    }

    @Override
    protected Integer getId(Plan plan) {
        return plan.getId();
    }

    @Override
    protected void setId(Plan plan, Integer id) {
        plan.setId(id);
    }
}
