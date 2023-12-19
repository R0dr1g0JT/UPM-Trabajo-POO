package upm.aplicacion.consola;

import upm.aplicacion.datos.modelos.Usuario;

public interface Command {
    void execute(Usuario usuarioLogueado, String[] values);

    String name();

    String help();
}
