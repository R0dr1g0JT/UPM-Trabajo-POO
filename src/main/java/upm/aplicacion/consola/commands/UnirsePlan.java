package upm.aplicacion.consola.commands;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioPlan;
import upm.aplicacion.servicios.ServicioUsuario;



public class UnirsePlan implements Command {
    private static final String NAME = "unirse-plan";
    private static final String HELP = ":<id-plan> Te permite unirte a un plan con un id";
    private final ServicioPlan servicioPlan;
    private final ServicioUsuario servicioUsuario;
    private final View view;

    public UnirsePlan (ServicioPlan servicioPlan, ServicioUsuario servicioUsuario, View view) {
        this.servicioPlan = servicioPlan;
        this.servicioUsuario = servicioUsuario;
        this.view = view;
    }

    @Override
    public void execute(String[] values) {
        if (values.length != 2) {
            throw new RuntimeException("El numero o tipo parámetros es incorrecto" + this.help());
        }
        Usuario usuario = this.servicioUsuario.buscarPorNombre(values[0]);
        this.servicioPlan.unirsePlan(Integer.valueOf(values[1]), usuario.getId());
        this.view.show("Has podido unirte al plan");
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
