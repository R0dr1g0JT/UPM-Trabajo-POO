package upm.aplicacion.consola.commands.usuario;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioUsuario;

public class CrearUsuario implements Command {
    private static final String NAME = "crear-usuario";
    private static final String HELP = ":<nombre>;<edad>;<movil>;<contraseña> Se crea un usuario cuando no estas logueado";
    private final ServicioUsuario servicioUsuario;
    private final View view;

    public CrearUsuario(ServicioUsuario servicioUsuario, View view) {
        this.servicioUsuario = servicioUsuario;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length !=4 ) {
            throw new BadCommandException(this.help());
        }
        if (usuarioLogueado != null) {
            throw new RuntimeException("No puedes crear un usuario una vez iniciada la sesión");
        }
        Usuario usuario = this.servicioUsuario.crear(
                Usuario.builder().nombre(values[0]).edad(Integer.valueOf(values[1]))
                        .movil(Integer.valueOf(values[2])).contrasena(values[3]).build());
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
