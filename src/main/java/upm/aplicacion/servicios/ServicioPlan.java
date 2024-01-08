package upm.aplicacion.servicios;

import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioActividad;
import upm.aplicacion.datos.repositorios.RepositorioPlan;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;
import upm.aplicacion.servicios.excepciones.NotFoundException;
import upm.aplicacion.servicios.excepciones.PermissionException;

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
        Plan plan = this.repositorioPlan.leer(id).orElseThrow(() -> new NotFoundException("El plan con ese id no existe :"));
        if (!this.verPlanesDisponibles().contains(plan)) {
            throw new NotFoundException("El plan no está disponible");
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
                    || (inicio.isBefore(inicioSubscrito) && fin.isAfter(inicioSubscrito))
                    || (inicio.isBefore(finSubscrito) && fin.isAfter(finSubscrito))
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
                -> new NotFoundException("El usuario con ese id no existe"));
        if (!this.repositorioPlan.verTodo().contains(plan)) {
            throw new NotFoundException("El plan no existe");
        }
        if (!plan.getDueno().equals(usuario)) {
            throw new PermissionException("El usuario no es el dueño, no se puede borrar");
        }
        this.repositorioPlan.borrarPorId(plan.getId());
    }

    public Plan actualizar(Integer idPlan, Plan planActualizado, Integer idUsuario) {
        Plan plan = this.repositorioPlan.leer(idPlan).orElseThrow(() -> new NotFoundException("El plan con ese id no existe"));
        if (!idUsuario.equals(plan.getDueno().getId())) {
            throw new PermissionException("No se puede actualizar el plan si no eres el propietario");
        }
        planActualizado.setId(plan.getId());
        planActualizado.setActividades(plan.getActividades());
        planActualizado.setParticipantes(plan.getParticipantes());
        this.repositorioPlan.actualizar(planActualizado);

        return planActualizado;
    }

    public List<Plan> verPlanesDisponibles() {
        List<Plan> planesDisponiblesOrdenados = new ArrayList<>();
        List<Plan> planesDisponibles = this.repositorioPlan.verPlanesDisponibles();

        while (!planesDisponibles.isEmpty()) {
            Plan mejor = null;
            for (Plan plan : planesDisponibles) {
                if (mejor == null || mejor.getFechaHora().isAfter(plan.getFechaHora()))
                    mejor = plan;
            }
            planesDisponibles.remove(mejor);
            planesDisponiblesOrdenados.add(mejor);
        }
        return planesDisponiblesOrdenados;
    }

    public List<Plan> verPlanesSubscritos(Integer idUsuario) {
        Usuario usuario = this.repositorioUsuario.leer(idUsuario).orElseThrow(()
                -> new NotFoundException("El usuario con ese id no existe"));
        return this.repositorioPlan.verPlanesSubscritos(usuario.getId());
    }

    public Plan anadirActividad(Integer idPlan, Integer idActividad, Integer idUsuario) {
        Plan plan = this.repositorioPlan.leer(idPlan).orElseThrow(()
                -> new NotFoundException("El plan con ese id no existe"));
        Usuario usuario = this.repositorioUsuario.leer(idUsuario).orElseThrow(()
                -> new NotFoundException("El usuario con ese id no existe"));
        Actividad actividad = this.repositorioActividad.leer(idActividad).orElseThrow(()
                -> new NotFoundException("La actividad con ese id no existe"));

        if (!usuario.equals(plan.getDueno())) {
            throw new PermissionException("El usuario no puede añadir actividades si no es el dueño :" + usuario);
        }
        plan.anadirActividad(actividad);
        this.repositorioPlan.actualizar(plan);
        return plan;
    }

    public Plan eliminarActividad(Integer idPlan, Integer idActividad, Integer idUsuario) {
        Plan plan = this.repositorioPlan.leer(idPlan).orElseThrow(()
                -> new NotFoundException("El plan con ese id no existe"));
        Usuario usuario = this.repositorioUsuario.leer(idUsuario).orElseThrow(()
                -> new NotFoundException("El usuario con ese id no existe"));
        Actividad actividad = this.repositorioActividad.leer(idActividad).orElseThrow(()
                -> new NotFoundException("La actividad con ese id no existe"));

        if (!usuario.equals(plan.getDueno())) {
            throw new PermissionException("El usuario no puede añadir actividades si no es el dueño :" + usuario);
        }
        plan.eliminarActividad(actividad);
        this.repositorioPlan.actualizar(plan);
        return plan;
    }

    public Plan unirsePlan(Integer idPlan, Integer idUsuario) {
        Plan plan = this.comprobarPlanEnPlanesDisponibles(idPlan);
        Usuario usuario = this.repositorioUsuario.leer(idUsuario).orElseThrow(()
                -> new NotFoundException("El usuario con ese id no existe"));
        if (plan.getParticipantes().contains(usuario)) {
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
                -> new NotFoundException("El usuario con ese id no existe"));
        plan.abandonarParticipante(usuario);
        this.repositorioPlan.actualizar(plan);
        return plan;
    }

    public float consultarCoste(Integer idPlan, Integer idUsuario) {
        Plan plan = this.repositorioPlan.leer(idPlan).orElseThrow(()
                -> new NotFoundException("El plan con ese id no existe"));
        Usuario usuario = this.repositorioUsuario.leer(idUsuario).orElseThrow(()
                -> new NotFoundException("El usuario con ese id no existe"));
        if (this.verPlanesSubscritos(idUsuario).isEmpty()) {
            throw new RuntimeException("Solo puedes ver el coste a un plan subscrito");
        }
        return plan.calcularCosteTotal(usuario.getEdad());
    }

    public int consultarTiempoTotalEnMinutos(Integer idPlan) {
        Plan plan = this.comprobarPlanEnPlanesDisponibles(idPlan);
        return plan.calcularTiempoTotalEnMinutos();
    }
}
