package upm.aplicacion.consola.commands.actividad;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.*;
import upm.aplicacion.servicios.ServicioActividad;


public class CrearActividad implements Command {
    private static final String NAME = "crear-actividad";
    private static final String HELP = ":<tipo>;<nombre>;<descripcion>;<duracion>;<coste>;<aforo> Se crea una actividad, es opcional poner el aforo, los decimales del coste se ponen con un punto y el tipo = Teatro/Cine/Generica";
    private static final String TIPO_UNO = "Teatro";
    private static final String TIPO_DOS = "Cine";
    private static final String TIPO_TRES = "Generica";

    private final ServicioActividad servicioActividad;
    private final View view;

    public CrearActividad(ServicioActividad servicioActividad, View view) {
        this.servicioActividad = servicioActividad;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length < 5 || values.length > 6) {
            throw new BadCommandException(this.help());
        }
        Actividad actividad;
        Integer aforo = null;
        if (values.length == 6) {
            aforo = Integer.valueOf(values[5]);
        }
        switch (values[0]) {
            case TIPO_UNO:
                actividad = this.servicioActividad.crear(new Teatro(values[1], values[2], Integer.valueOf(values[3]), Float.valueOf(values[4]), aforo));
                this.view.show(actividad.toString());
                break;
            case TIPO_DOS:
                actividad = this.servicioActividad.crear(new Cine(values[1], values[2], Integer.valueOf(values[3]), Float.valueOf(values[4]), aforo));
                this.view.show(actividad.toString());
                break;
            case TIPO_TRES:
                actividad = this.servicioActividad.crear(new Generica(values[1], values[2], Integer.valueOf(values[3]), Float.valueOf(values[4]), aforo));
                this.view.show(actividad.toString());
                break;
            default:
                throw new BadCommandException("El tipo de actividad es incorrecto, tiene que ser Teatro,Cine o Generica");
        }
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
