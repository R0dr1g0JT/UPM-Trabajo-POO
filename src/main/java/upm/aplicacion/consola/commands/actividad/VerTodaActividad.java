package upm.aplicacion.consola.commands.actividad;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioActividad;

import java.util.List;

public class VerTodaActividad implements Command {
    private static final String NAME = "ver-toda-actividad";
    private static final String HELP = ": Devuelve todas las actividades de la gestión de planes";
    private final ServicioActividad servicioActividad;
    private final View view;

    public VerTodaActividad(ServicioActividad servicioActividad, View view) {
        this.servicioActividad = servicioActividad;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length != 1) {
            throw new BadCommandException(this.help());
        }
        List<Actividad> actividades = this.servicioActividad.verTodo();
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
