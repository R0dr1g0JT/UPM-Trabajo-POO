package upm.aplicacion.consola.commands.plan;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;
import upm.aplicacion.servicios.ServicioPlan;

import java.time.LocalDateTime;

public class ActualizarPlan implements Command {
    private static final String NAME = "actualizar-plan";
    private static final String HELP = ":<id-plan>;<nombre>;<yyyy-mm-dd>;<lugar>;<aforo> " +
            "Te permite actualizar un plan, es opcional poner el aforo, pero las actividades y participantes seguirán siendo los mismos";
    private final ServicioPlan servicioPlan;
    private final RepositorioUsuario repositorioUsuario;
    private final View view;

    public ActualizarPlan(ServicioPlan servicioPlan, RepositorioUsuario repositorioUsuario, View view) {
        this.servicioPlan = servicioPlan;
        this.repositorioUsuario = repositorioUsuario;
        this.view = view;
    }

    @Override
    public void execute(String[] values) {
        if (values.length < 5 || values.length > 6) {
            throw new RuntimeException("El numero o tipo de parámetros es incorrecto " + this.help());
        }
        Integer aforo = null;
        if (values.length == 6)
            aforo = Integer.valueOf(values[5]);
        Plan planActualizado = new Plan(this.repositorioUsuario.leer(Integer.valueOf(values[0])).get(), values[2], LocalDateTime.parse(values[3]), values[4], aforo);
        Plan plan = this.servicioPlan.actualizar(Integer.valueOf(values[1]), planActualizado, Integer.valueOf(values[0]));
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
