package upm;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ListaPlanes {
    private List<Plan> lista;

    public ListaPlanes() {
        this(new ArrayList<>());
    }

    public ListaPlanes(List<Plan> lista) {
        this.lista = lista;
    }
}
