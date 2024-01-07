package upm.aplicacion.consola.commands.plan;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioPlan;

public class ConsultarCostePlan implements Command {
    private static final String NAME = "consultar-coste-plan";
    private static final String HELP = ":<id-plan> Te permite consultar el coste de un plan al que te has unido";
    private final ServicioPlan servicioPlan;
    private final View view;

    public ConsultarCostePlan(ServicioPlan servicioPlan, View view) {
        this.servicioPlan = servicioPlan;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length != 1) {
            throw new BadCommandException(this.help());
        }
        float coste = this.servicioPlan.consultarCoste(Integer.valueOf(values[0]), usuarioLogueado.getId());
        this.view.show(String.valueOf(coste) + "€");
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
