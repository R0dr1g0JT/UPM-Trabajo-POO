package upm.aplicacion.consola.commands.plan;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioPlan;

public class EliminarActividad implements Command {
    private static final String NAME = "eliminar-actividad";
    private static final String HELP = ":<id-plan>;<id-actividad> Elimina una actividad de un plan donde eres el propietario";
    private final ServicioPlan servicioPlan;
    private final View view;

    public EliminarActividad(ServicioPlan servicioPlan, View view) {
        this.servicioPlan = servicioPlan;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length != 2) {
            throw new BadCommandException(this.help());
        }
        this.servicioPlan.eliminarActividad(Integer.valueOf(values[0]), Integer.valueOf(values[1]), usuarioLogueado.getId());
        this.view.show("Se ha eliminado la actividad correctamente");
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
