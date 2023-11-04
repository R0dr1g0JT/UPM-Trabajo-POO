package upm.aplicacion.datos.repositorios.repositorios_lista;

import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;

import java.util.Optional;

public class RepositorioUsuarioLista extends RepositorioGenericoLista<Usuario> implements RepositorioUsuario {
    @Override
    public void crear(Usuario usuario) {
        int i = 0;
        while (i < this.verTodo().size() && (!usuario.getNombre().equals(this.verTodo().get(i).getNombre()))
                && (usuario.getMovil() != this.verTodo().get(i).getMovil())) {
            i++;
        }
        if (i < this.verTodo().size()) {
            throw new RuntimeException("El nombre o móvil ya se encuentra usado por otro usuario" + usuario);
        }
        super.crear(usuario);
    }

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
}
