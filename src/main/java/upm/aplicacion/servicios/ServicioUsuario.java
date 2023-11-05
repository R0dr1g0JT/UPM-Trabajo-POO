package upm.aplicacion.servicios;

import upm.aplicacion.datos.modelos.Actividad;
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

    public Optional<Usuario> buscarPorId(Integer idUsuario){
        return this.repositorioUsuario.buscarPorId(idUsuario);
    }

    public Optional<Usuario> buscarPorNombre(String nombre){
        return this.repositorioUsuario.buscarPorNombre(nombre);
    }

    public Optional<Usuario> buscarPorMovil(Integer movil){
        return this.repositorioUsuario.buscarPorMovil(movil);
    }

    public void actualizar(Integer idUsuario, String contrasena){
       Usuario usuario = this.repositorioUsuario.buscarPorId(idUsuario).orElseThrow(()
                -> new IllegalArgumentException("El usuario con ese id no existe, por tanto no se puede actualizar" + idUsuario));
        if(!usuario.getContrasena().equals(contrasena)){
            throw new RuntimeException("La contrasena para actualizar no coincide");
        }
       this.repositorioUsuario.actualizar(usuario);
    }

    public void borrarPorId(Integer idUsuario, String contrasena){
        Usuario usuario = this.repositorioUsuario.buscarPorId(idUsuario).orElseThrow(()
                -> new IllegalArgumentException("La actividad con ese id no existe, por tanto no se puede borrar" + idUsuario));
        if(!usuario.getContrasena().equals(contrasena)){
            throw new RuntimeException("La contrasena para borrar no coincide");
        }
        this.repositorioUsuario.borrarPorId(idUsuario);
    }
}
