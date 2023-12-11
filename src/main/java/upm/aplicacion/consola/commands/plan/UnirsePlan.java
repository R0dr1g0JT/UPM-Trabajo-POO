package upm.aplicacion.consola.commands.plan;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioPlan;



public class UnirsePlan implements Command {
    private static final String NAME = "unirse-plan";
    private static final String HELP = ":<id-plan> Te permite unirte a un plan";
    private final ServicioPlan servicioPlan;
    private final View view;

    public UnirsePlan (ServicioPlan servicioPlan, View view) {
        this.servicioPlan = servicioPlan;
        this.view = view;
    }

    @Override
    public void execute(String[] values) {
        if (values.length != 2) {
            throw new RuntimeException("El numero o tipo de parámetros es incorrecto" + this.help());
        }
        this.servicioPlan.unirsePlan(Integer.valueOf(values[1]), Integer.valueOf(values[0]));
        this.view.show("Has podido unirte al plan");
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
