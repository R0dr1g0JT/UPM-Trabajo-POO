package upm.aplicacion.consola.commands.actividad;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioActividad;

import java.util.List;

public class BuscarActividadesMayoresQueAforoYCoste implements Command {
    private static final String NAME = "buscar-actividades-mayores-que-aforo-y-coste";
    private static final String HELP = ":<aforo-minimo>;<coste-minimo> Devuelve una lista de actividades que tengan mayor el aforo y coste elegidos";
    private final ServicioActividad servicioActividad;
    private final View view;

    public BuscarActividadesMayoresQueAforoYCoste(ServicioActividad servicioActividad, View view) {
        this.servicioActividad = servicioActividad;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length != 2) {
            throw new BadCommandException(this.help());
        }
        List<Actividad> actividades = this.servicioActividad.buscarActividadesMayoresQueAforoYCoste(Integer.valueOf(values[0]), Float.valueOf(values[1]));
        this.view.show(actividades.toString());
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public String help() {
        return NAME + HELP;
    }

}
