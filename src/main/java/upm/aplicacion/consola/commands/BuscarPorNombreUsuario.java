package upm.aplicacion.consola.commands;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioUsuario;

public class BuscarPorNombreUsuario implements Command {

    private static final String NAME = "buscar-por-nombre-usuario";
    private static final String HELP = ":<nombre> Se busca un usuario por su nombre";
    private final ServicioUsuario servicioUsuario;
    private final View view;

    public BuscarPorNombreUsuario(ServicioUsuario servicioUsuario, View view) {
        this.servicioUsuario = servicioUsuario;
        this.view = view;
    }

    @Override
    public void execute(String[] values) {
        if (values.length != 1) {
            throw new RuntimeException("El numero o tipo parámetros es incorrecto" + this.help());
        }
        Usuario usuario = this.servicioUsuario.buscarPorNombre(values[0]);
        this.view.show(usuario.toString());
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