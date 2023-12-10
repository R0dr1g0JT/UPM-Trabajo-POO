package upm.aplicacion.servicios;

import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.repositorios.RepositorioActividad;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ServicioActividad {
    private final RepositorioActividad repositorioActividad;

    public ServicioActividad(RepositorioActividad repositorioActividad) {
        this.repositorioActividad = repositorioActividad;
    }

    public Actividad crear(Actividad actividad) {
        return this.repositorioActividad.crear(actividad);
    }

    public Optional<Actividad> leer(Integer idActividad) {
        return this.repositorioActividad.leer(idActividad);
    }

    public List<Actividad> buscarActividadesMayoresQueAforoYCoste(Integer aforoMin, Float costeMin){
        List<Actividad> actividades = new ArrayList<>();
        for (Actividad actividad : this.repositorioActividad.verTodo())
            if((actividad.getAforo() > aforoMin || actividad.getAforo() == null) && (actividad.getCoste() > costeMin))
                actividades.add(actividad);
        return actividades;
    }

    public float calcularCosteMedioTodasActividades(){
        float costeMedio = 0;
        for (Actividad actividad : this.repositorioActividad.verTodo())
            costeMedio += actividad.getCoste();
        return costeMedio;
    }
}
