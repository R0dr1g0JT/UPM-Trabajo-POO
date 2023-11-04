package upm.aplicacion.datos.repositorios;

import upm.aplicacion.datos.modelos.Usuario;

import java.util.Optional;

public interface RepositorioUsuario extends RepositorioGenerico<Usuario> {
    Optional<Usuario> buscarPorMovil(int movil);

    Optional<Usuario> buscarPorNombre(String nombre);

}
