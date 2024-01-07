package upm.aplicacion.consola.commands.plan;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioPlan;

public class ConsultarTiempoTotalPlan implements Command {
    private static final String NAME = "consultar-tiempo-total-plan";
    private static final String HELP = ":<id-plan> Devuelve el tiempo total de un plan disponible en minutos";
    private final ServicioPlan servicioPlan;
    private final View view;

    public ConsultarTiempoTotalPlan(ServicioPlan servicioPlan, View view) {
        this.servicioPlan = servicioPlan;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length != 1) {
            throw new BadCommandException(this.help());
        }
        int minutos = this.servicioPlan.consultarTiempoTotalEnMinutos(Integer.valueOf(values[0]));
        this.view.show(String.valueOf(minutos) + " minutos");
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

