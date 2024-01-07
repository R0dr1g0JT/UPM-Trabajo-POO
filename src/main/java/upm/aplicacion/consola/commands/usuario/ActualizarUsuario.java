package upm.aplicacion.consola.commands.usuario;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioUsuario;


public class ActualizarUsuario implements Command {
    private static final String NAME = "actualizar-usuario";
    private static final String HELP = ":<edad>;<contraseña> Se actualiza la edad y contraseña del usuario logueado";
    private final ServicioUsuario servicioUsuario;
    private final View view;

    public ActualizarUsuario(ServicioUsuario servicioUsuario, View view) {
        this.servicioUsuario = servicioUsuario;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length != 2) {
            throw new BadCommandException(this.help());
        }
        Usuario usuario = this.servicioUsuario.actualizar(
                Usuario.builder().nombre(usuarioLogueado.getNombre()).edad(Integer.valueOf(values[0]))
                        .movil(usuarioLogueado.getMovil()).contrasena(values[1]).build());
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
