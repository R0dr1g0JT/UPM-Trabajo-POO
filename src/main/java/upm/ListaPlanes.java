package upm;

import java.time.LocalDate;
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

    public String getPlanesFuturos() {
        LocalDate today = LocalDate.now();
        List<Plan> planesFuturos = new ArrayList<>();
        for (int contador = 0; contador < this.lista.size(); contador++) {
            if (this.lista.get(contador).getFecha().isAfter(today)) {
                planesFuturos.add(lista.get(contador));
            }
        }
        return planesFuturos.toString();
    }

    public String getPlanesSubcritos(Usuario usuario) {
        List<Plan> planesSubcritos = new ArrayList<>();
        for (int contador = 0; contador < this.lista.size(); contador++) {
            if (this.lista.get(contador).getParticipantes().contains(usuario)) {
                planesSubcritos.add(lista.get(contador));
            }
        }
        return planesSubcritos.toString();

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
