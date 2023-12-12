package upm.aplicacion.consola.commands.actividad;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.datos.modelos.Actividad;
import upm.aplicacion.datos.modelos.Cine;
import upm.aplicacion.datos.modelos.Generica;
import upm.aplicacion.datos.modelos.Teatro;
import upm.aplicacion.servicios.ServicioActividad;


public class CrearActividad implements Command {
    private static final String NAME = "crear-actividad";
    private static final String HELP = ":<tipo>;<nombre>;<descripcion>;<duracion>;<coste>;<opcional-aforo> Se crea una actividad, los decimales de coste se ponen con un punto y el tipo = Teatro/Cine/Generica";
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
    public void execute(String[] values) {
        if (values.length < 6 || values.length > 7) {
            throw new RuntimeException("El numero o tipo de parámetros es incorrecto " + this.help());
        }
        Actividad actividad;
        Integer aforo = null;
        if (values.length == 7) {
            aforo = Integer.valueOf(values[6]);
        }
        switch (values[1]) {
            case TIPO_UNO:
                actividad = this.servicioActividad.crear(new Teatro(values[2], values[3], Integer.valueOf(values[4]), Float.valueOf(values[5]), aforo));
                this.view.show(actividad.toString());
                break;
            case TIPO_DOS:
                actividad = this.servicioActividad.crear(new Cine(values[2], values[3], Integer.valueOf(values[4]), Float.valueOf(values[5]), aforo));
                this.view.show(actividad.toString());
                break;
            case TIPO_TRES:
                actividad = this.servicioActividad.crear(new Generica(values[2], values[3], Integer.valueOf(values[4]), Float.valueOf(values[5]), aforo));
                this.view.show(actividad.toString());
                break;
            default:
                throw new RuntimeException("El tipo de actividad es incorrecto");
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
