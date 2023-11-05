package upm.aplicacion.datos.repositorios.repositorios_lista;

import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioPlan;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RepositorioPlanMapa extends RepositorioGenericoMapa<Plan> implements RepositorioPlan {

    @Override
    public List<Plan> verPlanesSubscritos(Usuario usuario) {
        List<Plan> planesSubscritos = new ArrayList<>();
        for (int i = 0; i < this.verTodo().size(); i++) {
            if (this.verTodo().get(i).getParticipantes().contains(usuario)) {
                planesSubscritos.add(this.verTodo().get(i));
            }
        }
        return planesSubscritos;
    }

    @Override
    public List<Plan> verPlanesDisponibles() {
        List<Plan> planesDisponibles = new ArrayList<>();
        LocalDateTime fechaActual = LocalDateTime.now();
        for (int i = 0; i < this.verTodo().size(); i++) {
            if (this.verTodo().get(i).getFechaHora().isAfter(fechaActual)) {
                planesDisponibles.add(this.verTodo().get(i));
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
