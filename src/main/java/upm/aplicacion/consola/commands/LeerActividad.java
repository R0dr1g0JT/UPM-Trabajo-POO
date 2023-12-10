package upm.aplicacion.consola.commands;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.servicios.ServicioActividad;


public class LeerActividad implements Command {
    private static final String NAME = "leer-actividad";
    private static final String HELP = ":<id-actividad> Lee una actividad con un id";
    private final ServicioActividad servicioActividad;
    private final View view;

    public LeerActividad(ServicioActividad servicioActividad, View view) {
        this.servicioActividad = servicioActividad;
        this.view = view;
    }

    @Override
    public void execute(String[] values) {
        if (values.length != 1) {
            throw new RuntimeException("El numero o tipo parámetros es incorrecto" + this.help());
        }
        Actividad actividad = this.servicioActividad.leer(Integer.valueOf(values[0]));
        this.view.show(actividad.toString());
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
