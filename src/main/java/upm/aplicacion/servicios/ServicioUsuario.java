package upm.aplicacion.servicios;

import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;

import java.util.Optional;

public class ServicioUsuario {
    private final RepositorioUsuario repositorioUsuario;

    public ServicioUsuario(RepositorioUsuario repositorioUsuario) {
        this.repositorioUsuario = repositorioUsuario;
    }

    public void crear(Usuario usuario) {
        if (this.repositorioUsuario.buscarPorMovil(usuario.getMovil()).isPresent() || this.repositorioUsuario.buscarPorNombre(usuario.getNombre()).isPresent()) {
            throw new RuntimeException("El nombre o móvil ya existen, son únicos" + usuario.getNombre() + usuario.getMovil());
        }
        this.repositorioUsuario.crear(usuario);
    }
}
