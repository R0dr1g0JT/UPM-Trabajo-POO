package upm.aplicacion.consola.commands.plan;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;
import upm.aplicacion.servicios.ServicioPlan;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class CrearPlan implements Command {
    private static final String NAME = "crear-plan";
    private static final String HELP = ":<nombre>;<yyyy-mm-dd>;<lugar>;<aforo> Se crea un plan, es opcional poner el aforo";
    private final ServicioPlan servicioPlan;
    private final RepositorioUsuario repositorioUsuario;
    private final View view;

    public CrearPlan(ServicioPlan servicioPlan, RepositorioUsuario repositorioUsuario, View view) {
        this.servicioPlan = servicioPlan;
        this.repositorioUsuario = repositorioUsuario;
        this.view = view;
    }

    @Override
    public void execute(String[] values) {
        if (values.length < 4 || values.length > 5) {
            throw new RuntimeException("El numero o tipo de parámetros es incorrecto " + this.help());
        }
        Integer aforo = null;
        if (values.length == 5)
            aforo = Integer.valueOf(values[4]);
        Usuario usuario = this.repositorioUsuario.leer(Integer.valueOf(values[0])).get();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        Plan plan = this.servicioPlan.crear(new Plan(usuario, values[1], LocalDateTime.parse(values[2],formatter), values[3], aforo));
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
