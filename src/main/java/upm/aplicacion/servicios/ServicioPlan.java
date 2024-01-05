package upm.aplicacion.servicios;

import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioActividad;
import upm.aplicacion.datos.repositorios.RepositorioPlan;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ServicioPlan {
    private final RepositorioPlan repositorioPlan;
    private final RepositorioUsuario repositorioUsuario;
    private final RepositorioActividad repositorioActividad;

    public ServicioPlan(RepositorioPlan repositorioPlan, RepositorioUsuario repositorioUsuario, RepositorioActividad repositorioActividad) {
        this.repositorioPlan = repositorioPlan;
        this.repositorioUsuario = repositorioUsuario;
        this.repositorioActividad = repositorioActividad;
    }

    private Plan comprobarPlanEnPlanesDisponibles(Integer id) {
        Plan plan = this.repositorioPlan.leer(id).orElseThrow(() -> new IllegalArgumentException("El plan con ese id no existe :" + id));
        if (!this.verPlanesDisponibles().contains(plan)) {
            throw new RuntimeException("El plan no está disponible :" + plan);
        }
        return plan;
    }

    private void comprobarSolapamiento(Plan plan, Usuario usuario) {
        LocalDateTime inicio = plan.getFechaHora();
        LocalDateTime fin = plan.getFechaHora().plusMinutes(this.consultarTiempoTotalEnMinutos(plan.getId()));
        for (Plan subscrito : this.verPlanesSubscritos(usuario.getId())) {
            LocalDateTime inicioSubscrito = subscrito.getFechaHora();
            LocalDateTime finSubscrito = subscrito.getFechaHora().plusMinutes(this.consultarTiempoTotalEnMinutos(plan.getId()));
            if ((inicio.isAfter(inicioSubscrito) && fin.isBefore(finSubscrito))
                    || (inicio.isBefore(inicioSubscrito) && fin.isBefore(finSubscrito))
                    || (inicio.isAfter(inicioSubscrito) && fin.isAfter(finSubscrito))
                    || (inicio.isBefore(inicioSubscrito) && fin.isAfter(finSubscrito))) {
                throw new RuntimeException("Hay solapamiento entre planes :" + plan);
            }
        }
    }

    public Plan crear(Plan plan) {
        return this.repositorioPlan.crear(plan);
    }

    public void borrarPorId(Integer idPlan, Integer idUsuario) {
        Plan plan = this.comprobarPlanEnPlanesDisponibles(idPlan);
        Usuario usuario = this.repositorioUsuario.leer(idUsuario).orElseThrow(()
                -> new IllegalArgumentException("El usuario con ese id no existe :" + idUsuario));
        if (!this.repositorioPlan.verTodo().contains(plan)) {
            throw new RuntimeException("El plan no existe :" + plan);
        }
        if (!plan.getDueno().equals(usuario)) {
            throw new RuntimeException("El usuario no es el dueño, no se puede borrar :" + usuario);
        }
        this.repositorioPlan.borrarPorId(plan.getId());
    }

    public Plan actualizar(Integer idPlan, Plan planActualizado, Integer idUsuario) {
        Plan plan = this.repositorioPlan.leer(idPlan).orElseThrow(() -> new IllegalArgumentException("El plan con ese id no existe :" + idPlan));
        if (!idUsuario.equals(plan.getDueno().getId())) {
            throw new RuntimeException("No se puede actualizar el plan si no eres el propietario");
        }
        planActualizado.setId(plan.getId());
        planActualizado.setActividades(plan.getActividades());
        planActualizado.setParticipantes(plan.getParticipantes());
        this.repositorioPlan.actualizar(planActualizado);

        return planActualizado;
    }

    public List<Plan> verPlanesDisponibles() {
        List<Plan> planesDisponibles = new ArrayList<>();
        List<Plan> copiaRepositorioPlan = this.repositorioPlan.verPlanesDisponibles();

        while (!copiaRepositorioPlan.isEmpty()) {
            Plan mejor = null;
            for (Plan plan : copiaRepositorioPlan) {
                if (mejor == null || mejor.getFechaHora().isAfter(plan.getFechaHora()))
                    mejor = plan;
            }
            copiaRepositorioPlan.remove(mejor);
            planesDisponibles.add(mejor);
        }
        return planesDisponibles;
    }

    public List<Plan> verPlanesSubscritos(Integer idUsuario) {
        Usuario usuario = this.repositorioUsuario.leer(idUsuario).orElseThrow(()
                -> new RuntimeException("El usuario con ese id no existe :" + idUsuario));
        return this.repositorioPlan.verPlanesSubscritos(usuario.getId());
    }

    public Plan anadirActividad(Integer idPlan, Integer idActividad, Integer idUsuario) {
        Plan plan = this.repositorioPlan.leer(idPlan).orElseThrow(()
                -> new RuntimeException("El plan con ese id no existe :" + idPlan));
        Usuario usuario = this.repositorioUsuario.leer(idUsuario).orElseThrow(()
                -> new RuntimeException("El usuario con ese id no existe :" + idUsuario));
        Actividad actividad = this.repositorioActividad.leer(idActividad).orElseThrow(()
                -> new RuntimeException("La actividad con ese id no existe :" + idUsuario));

        if (!usuario.equals(plan.getDueno())) {
            throw new RuntimeException("El usuario no puede añadir actividades si no es el dueño :" + usuario);
        }
        plan.anadirActividad(actividad);
        return plan;
    }

    public Plan unirsePlan(Integer idPlan, Integer idUsuario) {
        Plan plan = this.comprobarPlanEnPlanesDisponibles(idPlan);
        Usuario usuario = this.repositorioUsuario.leer(idUsuario).orElseThrow(()
                -> new RuntimeException("El usuario con ese id no existe :" + idUsuario));
        if(plan.getParticipantes().contains(usuario)){
            throw new RuntimeException("No te puedes unir 2 veces al mismo plan");
        }
        this.comprobarSolapamiento(plan, usuario);
        plan.unirseParticipante(usuario);
        this.repositorioPlan.actualizar(plan);
        return plan;
    }

    public Plan abandonarPlan(Integer idPlan, Integer idUsuario) {
        Plan plan = this.comprobarPlanEnPlanesDisponibles(idPlan);
        Usuario usuario = this.repositorioUsuario.leer(idUsuario).orElseThrow(()
                -> new RuntimeException("El usuario con ese id no existe :" + idUsuario));
        plan.abandonarParticipante(usuario);
        this.repositorioPlan.actualizar(plan);
        return plan;
    }

    public float consultarCoste(Integer idPlan, Integer idUsuario) {
        Plan plan = this.repositorioPlan.leer(idPlan).orElseThrow(()
                -> new RuntimeException("El plan con ese id no existe :" + idPlan));
        Usuario usuario = this.repositorioUsuario.leer(idUsuario).orElseThrow(()
                -> new RuntimeException("El usuario con ese id no existe :" + idUsuario));
        if (this.verPlanesSubscritos(idUsuario).isEmpty()) {
            throw new RuntimeException("Solo puedes ver el coste a un plan subscrito :" + plan);
        }
        return plan.calcularCosteTotal(usuario.getEdad());
    }

    public int consultarTiempoTotalEnMinutos(Integer idPlan) {
        Plan plan = this.comprobarPlanEnPlanesDisponibles(idPlan);
        return plan.calcularTiempoTotalEnMinutos();
    }
}
