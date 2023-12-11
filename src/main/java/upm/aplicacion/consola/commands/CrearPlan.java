package upm.aplicacion.consola.commands;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioPlan;
import upm.aplicacion.servicios.ServicioUsuario;

import java.time.LocalDateTime;


public class CrearPlan implements Command {
    private static final String NAME = "crear-plan";
    private static final String HELP = ":<nombre>;<yyyy-mm-dd>;<lugar>;<opcional-aforo> Se crea un plan";
    private final ServicioPlan servicioPlan;
    private final ServicioUsuario servicioUsuario;
    private final View view;

    public CrearPlan(ServicioPlan servicioPlan, ServicioUsuario servicioUsuario, View view) {
        this.servicioPlan = servicioPlan;
        this.servicioUsuario = servicioUsuario;
        this.view = view;
    }

    @Override
    public void execute(String[] values) {
        if (values.length != 4 && values.length != 5) {
            throw new RuntimeException("El numero o tipo parámetros es incorrecto" + this.help());
        }
        String aforo = null;
        if(values.length == 5)
            aforo = values[4];
        Usuario usuario = this.servicioUsuario.leer(Integer.valueOf(values[0]));
        Plan plan = this.servicioPlan.crear(new Plan(usuario, values[1], LocalDateTime.parse(values[2] + "T:00:00:00"), values[3], Integer.valueOf(aforo)));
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
