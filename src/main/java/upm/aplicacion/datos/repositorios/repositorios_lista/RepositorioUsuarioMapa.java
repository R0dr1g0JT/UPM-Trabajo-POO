package upm.aplicacion.datos.repositorios.repositorios_lista;

import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;

import java.util.Optional;

public class RepositorioUsuarioMapa extends RepositorioGenericoMapa<Usuario> implements RepositorioUsuario {

    @Override
    public Optional<Usuario> buscarPorMovil(int movil) {
        int i = 0;
        while (i < this.verTodo().size() && this.verTodo().get(i).getMovil() != movil) {
            i++;
        }
        if (i < this.verTodo().size()) {
            return Optional.ofNullable(this.verTodo().get(i));
        } else {
            return Optional.empty();
        }

    }

    @Override
    public Optional<Usuario> buscarPorNombre(String nombre) {
        int i = 0;
        while (i < this.verTodo().size() && !this.verTodo().get(i).getNombre().equals(nombre)) {
            i++;
        }
        if (i < this.verTodo().size()) {
            return Optional.ofNullable(this.verTodo().get(i));
        } else {
            return Optional.empty();
        }
    }

    @Override
    protected Integer getId(Usuario usuario) {
        return usuario.getMovil();
    }

    @Override
    protected void setId(Usuario usuario, Integer id) {
        usuario.setId(id);
    }
}
