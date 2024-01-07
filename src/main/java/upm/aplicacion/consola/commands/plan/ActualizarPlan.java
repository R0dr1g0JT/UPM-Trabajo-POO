package upm.aplicacion.consola.commands.plan;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioPlan;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ActualizarPlan implements Command {
    private static final String NAME = "actualizar-plan";
    private static final String HELP = ":<id-plan>;<nombre>;<dd/MM/yyyy-HH.mm6>;<lugar>;<aforo> " +
            "Te permite actualizar un plan, es opcional poner el aforo, pero las actividades y los participantes seguirán siendo los mismos";
    private final ServicioPlan servicioPlan;
    private final View view;

    public ActualizarPlan(ServicioPlan servicioPlan, View view) {
        this.servicioPlan = servicioPlan;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length < 4 || values.length > 5) {
            throw new BadCommandException(this.help());
        }

        Integer aforo = null;
        if (values.length == 5)
            aforo = Integer.valueOf(values[4]);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy-HH.mm.ss");
        LocalDateTime fechaHora = LocalDateTime.parse(values[2] + ".00", formatter);

        Plan planActualizado = new Plan(usuarioLogueado, values[1], fechaHora, values[3], aforo);

        Plan plan = this.servicioPlan.actualizar(Integer.valueOf(values[0]), planActualizado, usuarioLogueado.getId());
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
