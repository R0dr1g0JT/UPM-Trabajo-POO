package upm.aplicacion.consola.commands.actividad;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioActividad;

public class CalcularCosteMedioTodasActividades implements Command {
    private static final String NAME = "calcular-coste-medio-todas-actividades";
    private static final String HELP = ": Se calcula el coste medio de todas las actividades de la aplicacion";
    private final ServicioActividad servicioActividad;
    private final View view;

    public CalcularCosteMedioTodasActividades(ServicioActividad servicioActividad, View view) {
        this.servicioActividad = servicioActividad;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length != 1) {
            throw new BadCommandException(this.help());
        }
        float num = this.servicioActividad.calcularCosteMedioTodasActividades();
        this.view.show(String.valueOf(num) + "€");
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
