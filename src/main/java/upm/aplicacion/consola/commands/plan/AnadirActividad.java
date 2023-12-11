package upm.aplicacion.consola.commands.plan;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.servicios.ServicioPlan;

public class AnadirActividad implements Command {
    private static final String NAME = "anadir-actividad";
    private static final String HELP = ":<id-plan>;<id-actividad> Añade una actividad a un plan donde eres el propietario";
    private final ServicioPlan servicioPlan;
    private final View view;

    public AnadirActividad (ServicioPlan servicioPlan, View view) {
        this.servicioPlan = servicioPlan;
        this.view = view;
    }

    @Override
    public void execute(String[] values) {
        if (values.length != 3) {
            throw new RuntimeException("El numero o tipo de parámetros es incorrecto" + this.help());
        }
        this.servicioPlan.anadirActividad(Integer.valueOf(values[1]), Integer.valueOf(values[2]), Integer.valueOf(values[0]));
        this.view.show("Se ha añadido la actividad correctamente");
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
