package upm.aplicacion.consola.commands.plan;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioPlan;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class CrearPlan implements Command {
    private static final String NAME = "crear-plan";
    private static final String HELP = ":<nombre>;<dd/MM/yyyy-HH.mm>;<lugar>;<aforo> Se crea un plan, es opcional poner el aforo";
    private final ServicioPlan servicioPlan;
    private final View view;

    public CrearPlan(ServicioPlan servicioPlan, View view) {
        this.servicioPlan = servicioPlan;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length < 3 || values.length > 4) {
            throw new BadCommandException(this.help());
        }

        Integer aforo = null;
        if (values.length == 4)
            aforo = Integer.valueOf(values[3]);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy-HH.mm.ss");
        LocalDateTime fechaHora = LocalDateTime.parse(values[1] + ".00", formatter);

        Plan plan = this.servicioPlan.crear(new Plan(usuarioLogueado, values[0], fechaHora, values[2], aforo));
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
