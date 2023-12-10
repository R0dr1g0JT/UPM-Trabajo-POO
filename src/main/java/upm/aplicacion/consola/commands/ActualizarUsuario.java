package upm.aplicacion.consola.commands;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioUsuario;


public class ActualizarUsuario implements Command {
    private static final String NAME = "actualizar-usuario";
    private static final String HELP = ":<nombre>;<edad>;<movil>;<contraseña> Se actualiza el usuario, solo se puede cambiar edad y contraseña";
    private final ServicioUsuario servicioUsuario;
    private final View view;

    public ActualizarUsuario(ServicioUsuario servicioUsuario, View view) {
        this.servicioUsuario = servicioUsuario;
        this.view = view;
    }

    @Override
    public void execute(String[] values) {
        if (values.length != 4) {
            throw new RuntimeException("El numero o tipo parámetros es incorrecto" + this.help());
        }
        Usuario usuario = this.servicioUsuario.actualizar(new Usuario(values[0], Integer.valueOf(values[1]),Integer.valueOf(values[2]),values[3]));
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
