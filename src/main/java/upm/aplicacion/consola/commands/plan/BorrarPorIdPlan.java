package upm.aplicacion.consola.commands.plan;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioPlan;

public class BorrarPorIdPlan implements Command {
    private static final String NAME = "borrar-por-id-plan";
    private static final String HELP = ":<id-plan> Se borra un plan pero solo si eres el dueño";
    private final ServicioPlan servicioPlan;
    private final View view;

    public BorrarPorIdPlan(ServicioPlan servicioPlan, View view) {
        this.servicioPlan = servicioPlan;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length != 1) {
            throw new BadCommandException(this.help());
        }
        this.servicioPlan.borrarPorId(Integer.valueOf(values[0]), usuarioLogueado.getId());
        this.view.show("El plan ha sido borrado");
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
