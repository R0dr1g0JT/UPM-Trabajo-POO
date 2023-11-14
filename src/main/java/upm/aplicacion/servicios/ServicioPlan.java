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

    private Plan comprobarExistenciaEnPlanesDisponibles(Integer id) {
        Plan plan = this.repositorioPlan.buscarPorId(id).orElseThrow(() -> new IllegalArgumentException("El plan con ese id no existe" + id));
        if (!this.verPlanesDisponibles().contains(plan)) {
            throw new RuntimeException("El plan no está disponible" + plan);
        }
        return plan;
    }

    private void comprobarExistenciaDeUsuario(Usuario usuario) {
        if (this.repositorioUsuario.buscarPorNombre(usuario.getNombre()).isEmpty()) {
            throw new RuntimeException("El usuario no existe" + usuario);
        }
    }

    private void comprobarSolapamiento(Plan plan, Usuario usuario) {
        LocalDateTime inicio = plan.getFechaHora();
        LocalDateTime fin = plan.getFechaHora().plusMinutes(this.consultarTiempoTotalEnMinutos(plan.getId()));
        for (Plan subscrito : this.verPlanesSubscritos(usuario)) {
            LocalDateTime inicioSubscrito = subscrito.getFechaHora();
            LocalDateTime finSubscrito = subscrito.getFechaHora().plusMinutes(this.consultarTiempoTotalEnMinutos(plan.getId()));
            if ((inicio.isAfter(inicioSubscrito) && fin.isBefore(finSubscrito))
                    || (inicio.isBefore(inicioSubscrito) && fin.isBefore(finSubscrito))
                    || (inicio.isAfter(inicioSubscrito) && fin.isAfter(finSubscrito))
                    || (inicio.isBefore(inicioSubscrito) && fin.isAfter(finSubscrito))) {
                throw new RuntimeException("Hay solapamiento entre planes" + plan);
            }
        }
    }

    public void crear(Plan plan) {
        this.repositorioPlan.crear(plan);
    }

    public void actualizar(Plan plan, Usuario usuario) {
        Plan planActualizado = this.comprobarExistenciaEnPlanesDisponibles(plan.getId());
        if (!plan.getDueno().equals(usuario)) {
            throw new RuntimeException("El usuario no es el dueño, no se puede actualizar" + usuario);
        }
        this.repositorioPlan.actualizar(planActualizado);
    }

    public void borrarPorId(Integer idPlan, Usuario usuario) {
        Plan plan = this.comprobarExistenciaEnPlanesDisponibles(idPlan);
        if (!this.repositorioPlan.verTodo().contains(plan)) {
            throw new RuntimeException("El plan no existe" + plan);
        }
        if (!plan.getDueno().equals(usuario)) {
            throw new RuntimeException("El usuario no es el dueño, no se puede borrar" + usuario);
        }
        this.repositorioPlan.borrarPorId(plan.getId());
    }

    public Optional<Plan> buscarPorId(int id) {
        return this.repositorioPlan.buscarPorId(id);
    }

    public List<Plan> verPlanesDisponibles() {
        return this.repositorioPlan.verPlanesDisponibles();
    }

    public List<Plan> verPlanesSubscritos(Usuario usuario) {
        return this.repositorioPlan.verPlanesSubscritos(usuario);
    }

    public void unirsePlan(Integer idPlan, Usuario usuario) {
        Plan plan = this.comprobarExistenciaEnPlanesDisponibles(idPlan);
        this.comprobarExistenciaDeUsuario(usuario);
        this.comprobarSolapamiento(plan, usuario);
        plan.unirseParticipante(usuario);
        this.repositorioPlan.actualizar(plan);
    }

    public void abandonarPlan(Integer idPlan, Usuario usuario) {
        Plan plan = this.comprobarExistenciaEnPlanesDisponibles(idPlan);
        plan.abandonarParticipante(usuario);
        this.repositorioPlan.actualizar(plan);
    }

    public float consultarCoste(Integer idPlan, Usuario usuario) {
        Plan plan = this.repositorioPlan.buscarPorId(idPlan).orElseThrow(() -> new IllegalArgumentException("El plan con ese id no existe" + idPlan));
        this.comprobarExistenciaDeUsuario(usuario);
        if (!this.verPlanesSubscritos(usuario).contains(plan)) {
            throw new RuntimeException("Solo puedes ver el coste a un plan subscrito" + plan);
        }
        return plan.calcularCosteTotal(usuario.getEdad());
    }

    public int consultarTiempoTotalEnMinutos(Integer idPlan) {
        Plan plan = this.comprobarExistenciaEnPlanesDisponibles(idPlan);
        return plan.calcularTiempoTotalEnMinutos();
    }
}
