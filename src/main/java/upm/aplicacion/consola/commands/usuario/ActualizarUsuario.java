package upm.aplicacion.consola.commands.usuario;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;
import upm.aplicacion.servicios.ServicioUsuario;


public class ActualizarUsuario implements Command {
    private static final String NAME = "actualizar-usuario";
    private static final String HELP = ":<edad>;<contraseña> Se actualiza la edad y contraseña del usuario";
    private final ServicioUsuario servicioUsuario;
    private final RepositorioUsuario repositorioUsuario;
    private final View view;

    public ActualizarUsuario(ServicioUsuario servicioUsuario, RepositorioUsuario repositorioUsuario, View view) {
        this.servicioUsuario = servicioUsuario;
        this.repositorioUsuario = repositorioUsuario;
        this.view = view;
    }

    @Override
    public void execute(String[] values) {
        if (values.length != 3) {
            throw new RuntimeException("El numero o tipo de parámetros es incorrecto " + this.help());
        }
        Usuario login = this.repositorioUsuario.leer(Integer.valueOf(values[0])).get();
        Usuario usuario = this.servicioUsuario.actualizar(new Usuario(login.getNombre(), Integer.valueOf(values[1]), login.getMovil(), values[2]));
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
