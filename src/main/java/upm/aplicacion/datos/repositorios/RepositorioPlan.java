package upm.aplicacion.datos.repositorios;

import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;

import java.util.ArrayList;
import java.util.List;

public class RepositorioPlan {
    private final List<Plan> lista;

    public RepositorioPlan() {
        this(new ArrayList<>());
    }

    public RepositorioPlan(List<Plan> lista) {
        this.lista = lista;
    }

    public void anadirPlan(Plan plan, Usuario usuario) {
        if (plan.getNombreDueno().equalsIgnoreCase(usuario.getNombre()) && usuario.isLogin() && !lista.contains(plan)) {
            lista.add(plan);
        }
    }

    public void eliminarPlan(Plan plan, Usuario usuario) {
        if (plan.getNombreDueno().equals(usuario.getNombre()) && usuario.isLogin()) {
            this.lista.remove(plan);
        }
    }

    public List<Plan> getLista() {
        return lista;
    }

    public String toString() {
        return "ListaPlanes{" +
                "lista=" + lista +
                '}';
    }
}
