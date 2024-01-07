package upm.aplicacion.consola.commands.plan;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioPlan;

import java.util.List;

public class VerPlanesDisponibles implements Command {
    private static final String NAME = "ver-planes-disponibles";
    private static final String HELP = ": Devuelve todos los planes disponibles que hay desde la hora actual hacia el futuro";
    private final ServicioPlan servicioPlan;
    private final View view;

    public VerPlanesDisponibles(ServicioPlan servicioPlan, View view) {
        this.servicioPlan = servicioPlan;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length != 1) {
            throw new BadCommandException(this.help());
        }
        List<Plan> planes = this.servicioPlan.verPlanesDisponibles();
        this.view.show(planes.toString());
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
