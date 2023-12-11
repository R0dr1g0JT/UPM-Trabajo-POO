package upm.aplicacion.consola.commands;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.servicios.ServicioPlan;

public class ConsultarCoste implements Command {
    private static final String NAME = "consultar-coste";
    private static final String HELP = ":<id-plan> Te permite consultar el coste de un plan subscrito";
    private final ServicioPlan servicioPlan;
    private final View view;

    public ConsultarCoste (ServicioPlan servicioPlan, View view) {
        this.servicioPlan = servicioPlan;
        this.view = view;
    }

    @Override
    public void execute(String[] values) {
        if (values.length != 2) {
            throw new RuntimeException("El numero o tipo parámetros es incorrecto" + this.help());
        }
        float coste = this.servicioPlan.consultarCoste(Integer.valueOf(values[1]), Integer.valueOf(values[0]));
        this.view.show(String.valueOf(coste)+ "€");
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
