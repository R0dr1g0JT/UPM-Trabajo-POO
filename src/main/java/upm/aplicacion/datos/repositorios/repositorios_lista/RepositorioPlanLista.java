package upm.aplicacion.datos.repositorios.repositorios_lista;

import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioPlan;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RepositorioPlanLista extends RepositorioGenericoLista<Plan> implements RepositorioPlan {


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
    public void unirsePlan(Plan plan, Usuario usuario) {
        if (!this.verPlanesDisponibles().contains(plan)) {
            throw new RuntimeException("El plan elegido no se encuentra disponible" + plan);
        }
        this.comprobarSolapamiento(plan, usuario);
        plan.unirseParticipante(usuario);
    }

    private void comprobarSolapamiento(Plan plan, Usuario usuario) {
        LocalDateTime inicio = plan.getFechaHora();
        LocalDateTime fin = plan.getFechaHora().plusMinutes(this.consultarTiempoTotal(plan));
        for (Plan subscrito : this.verPlanesSubscritos(usuario)) {
            if (fin.isAfter(subscrito.getFechaHora())
                    || inicio.isBefore(subscrito.getFechaHora().plusMinutes(this.consultarTiempoTotal(plan)))) {
                throw new RuntimeException("Hay solapamiento entre planes" + plan);
            }
        }
    }

    @Override
    public void abandonarPlan(Plan plan, Usuario usuario) {
        if (!this.verPlanesDisponibles().contains(plan)) {
            throw new RuntimeException("No se puede abandonar un plan del pasado o el plan seleccionado no existe" + plan);
        }
        plan.abandonarParticipante(usuario);
    }

    @Override
    public void modificarPlan(Plan plan, Usuario usuario) {
        this.comprobarExisteEntidadEnLista(plan);
        //no sé si tengo que añadir update en clase padre, el problema es que en usuario ni en actividad necesito el update
    }

    @Override
    public void borrarPlan(Plan plan, Usuario usuario) { // por revisar
        if (!plan.getDueno().equals(usuario)) {
            throw new RuntimeException("El dueño es el único que puede borrar el plan" + plan);
        }
        this.borrarPorId(this.getId(plan));
    }

    @Override
    public void anadirActividad(Plan plan, Actividad actividad, Usuario usuario) {
        if (!plan.getDueno().equals(usuario)) {
            throw new RuntimeException("El dueño es el único que puede añadir actividades" + plan);
        }
        plan.anadirActividad(actividad);
    }

    @Override
    public float consultarCoste(Plan plan, Usuario usuario) {
        this.comprobarExisteEntidadEnLista(plan);
        return plan.calcularCosteTotal(usuario);
    }

    @Override
    public int consultarTiempoTotal(Plan plan) {
        this.comprobarExisteEntidadEnLista(plan);
        return plan.calcularTiempoTotal();
    }


}
