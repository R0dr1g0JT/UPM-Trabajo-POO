package upm.aplicacion.consola.commands.usuario;

import upm.aplicacion.consola.Command;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.servicios.ServicioUsuario;

import java.util.List;

public class BuscarUsuariosEnPlanesMayoresADuracionYNumActividades implements Command {
    private static final String NAME = "buscar-usuarios-en-planes-mayores-a-duracion-y-num-actividades";
    private static final String HELP = ":<duracion>;<numero-Actividades> Ves los usuarios que participan en planes que superen la duración y el número de actividades elegido";
    private final ServicioUsuario servicioUsuario;
    private final View view;

    public BuscarUsuariosEnPlanesMayoresADuracionYNumActividades(ServicioUsuario servicioUsuario, View view) {
        this.servicioUsuario = servicioUsuario;
        this.view = view;
    }

    @Override
    public void execute(Usuario usuarioLogueado, String[] values) {
        if (values.length != 2) {
            throw new BadCommandException(this.help());
        }
        List<Usuario> usuarios = this.servicioUsuario.buscarUsuariosEnPlanesMayoresADuracionYNumActividades(Integer.valueOf(values[0]), Integer.valueOf(values[1]));
        this.view.show(usuarios.toString());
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