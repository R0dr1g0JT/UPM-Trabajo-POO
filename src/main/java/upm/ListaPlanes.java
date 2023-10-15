package upm;

import java.util.ArrayList;
import java.util.List;

public class ListaPlanes {
    private final List<Plan> lista;

    public ListaPlanes() {
        this(new ArrayList<>());
    }

    public ListaPlanes(List<Plan> lista) {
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
