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

    public Optional<Usuario> leer(Integer idUsuario) {
        return this.repositorioUsuario.leer(idUsuario);
    }

    public Usuario buscarPorNombre(String nombre) {
        if(this.repositorioUsuario.buscarPorNombre(nombre).isEmpty())
            throw new RuntimeException("No existe un usuario con ese nombre");
        return this.repositorioUsuario.buscarPorNombre(nombre).get();
    }

    public Usuario buscarPorMovil(Integer movil) {
        if(this.repositorioUsuario.buscarPorMovil(movil).isEmpty())
            throw new RuntimeException("No existe un usuario con ese móvil");
        return this.repositorioUsuario.buscarPorMovil(movil).get();
    }

    public void actualizar(Usuario usuario) {
        Usuario usuarioActualizado = this.repositorioUsuario.leer(usuario.getId()).orElseThrow(()
                -> new IllegalArgumentException("El usuario con ese id no existe, por tanto no se puede actualizar" + usuario));
        this.repositorioUsuario.actualizar(usuarioActualizado);
    }

    public void borrarPorId(Integer idUsuario, String contrasena) {
        Usuario usuario = this.repositorioUsuario.leer(idUsuario).orElseThrow(()
                -> new IllegalArgumentException("La actividad con ese id no existe, por tanto no se puede borrar" + idUsuario));
        if (!usuario.getContrasena().equals(contrasena)) {
            throw new RuntimeException("La contrasena para borrar no coincide");
        }
        this.repositorioUsuario.borrarPorId(idUsuario);
    }
}
