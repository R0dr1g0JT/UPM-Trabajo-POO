package upm.aplicacion.consola.commands;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.servicios.ServicioPlan;


public class LeerPlan implements Command {
    private static final String NAME = "leer-plan";
    private static final String HELP = ":<id-plan> Lee un plan con un id";
    private final ServicioPlan servicioPlan;
    private final View view;

    public LeerPlan (ServicioPlan servicioPlan, View view) {
        this.servicioPlan = servicioPlan;
        this.view = view;
    }

    @Override
    public void execute(String[] values) {
        if (values.length != 1) {
            throw new RuntimeException("El numero o tipo parámetros es incorrecto" + this.help());
        }
        Plan plan = this.servicioPlan.leer(Integer.valueOf(values[0]));
        this.view.show(plan.toString());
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
