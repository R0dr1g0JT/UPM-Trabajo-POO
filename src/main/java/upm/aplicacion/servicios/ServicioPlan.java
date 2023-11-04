package upm.aplicacion.servicios;

import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioPlan;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class ServicioPlan {
    private RepositorioPlan repositorioPlan;
    private RepositorioUsuario repositorioUsuario;

    public ServicioPlan(RepositorioPlan repositorioPlan, RepositorioUsuario repositorioUsuario) {
        this.repositorioPlan = repositorioPlan;
        this.repositorioUsuario = repositorioUsuario;
    }

    private void comprobarExistenciaEnPlanesDisponibles(Plan plan) {
        if (!this.verPlanesDisponibles().contains(plan)) {
            throw new RuntimeException("El plan no existe" + plan);
        }
    }

    private void comprobarExistenciaDeUsuario(Usuario usuario) {
        if (this.repositorioUsuario.buscarPorNombre(usuario.getNombre()).isEmpty()) {
            throw new RuntimeException("El usuario no existe" + usuario);
        }
    }

    private void comprobarSolapamiento(Plan plan, Usuario usuario) {
        LocalDateTime inicio = plan.getFechaHora();
        LocalDateTime fin = plan.getFechaHora().plusMinutes(this.consultarTiempoTotalEnMinutos(plan));
        for (Plan subscrito : this.verPlanesSubscritos(usuario)) {
            if (fin.isAfter(subscrito.getFechaHora())
                    || inicio.isBefore(subscrito.getFechaHora().plusMinutes(this.consultarTiempoTotalEnMinutos(plan)))) {
                throw new RuntimeException("Hay solapamiento entre planes" + plan);
            }
        }
    }

    public void crear(Plan plan) {
        this.repositorioPlan.crear(plan);
    }

    public void actualizar(Plan plan, Usuario usuario) {
        this.comprobarExistenciaEnPlanesDisponibles(plan);
        if (!plan.getDueno().equals(usuario)) {
            throw new RuntimeException("El usuario no es el dueño, no se puede actualizar" + usuario);
        }
        this.repositorioPlan.actualizar(plan);
    }

    public void borrar(Plan plan, Usuario usuario) {
        if (!this.repositorioPlan.verTodo().contains(plan)) {
            throw new RuntimeException("El plan no existe" + plan);
        }
        if (!plan.getDueno().equals(usuario)) {
            throw new RuntimeException("El usuario no es el dueño, no se puede borrar" + usuario);
        }
        this.repositorioPlan.borrarPorId(this.repositorioPlan.getId(plan));
    }

    public Optional<Plan> buscar(int id) {
        return this.repositorioPlan.buscarPorId(id);
    }

    public List<Plan> verPlanesDisponibles() {
        return this.repositorioPlan.verPlanesDisponibles();
    }

    public List<Plan> verPlanesSubscritos(Usuario usuario) {
        return this.repositorioPlan.verPlanesSubscritos(usuario);
    }

    public void unirsePlan(Plan plan, Usuario usuario) {
        this.comprobarExistenciaDeUsuario(usuario);
        this.comprobarExistenciaEnPlanesDisponibles(plan);
        this.comprobarSolapamiento(plan, usuario);
        plan.unirseParticipante(usuario);
        this.repositorioPlan.actualizar(plan);
    }

    public void abandonarPlan(Plan plan, Usuario usuario) {
        this.comprobarExistenciaEnPlanesDisponibles(plan);
        plan.abandonarParticipante(usuario);
        this.repositorioPlan.actualizar(plan);
    }

    public float consultarCoste(Plan plan, Usuario usuario) {
        this.comprobarExistenciaDeUsuario(usuario);
        if (!this.verPlanesSubscritos(usuario).contains(plan)) {
            throw new RuntimeException("Solo puedes ver el coste a un plan subscrito" + plan);
        }
        return plan.calcularCosteTotal(usuario);
    }

    public int consultarTiempoTotalEnMinutos(Plan plan) {
        return plan.calcularTiempoTotalEnMinutos();
    }
}
