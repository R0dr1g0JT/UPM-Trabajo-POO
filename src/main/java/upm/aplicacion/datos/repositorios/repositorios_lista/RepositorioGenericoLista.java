package upm.aplicacion.datos.repositorios.repositorios_lista;

import upm.aplicacion.datos.repositorios.RepositorioGenerico;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class RepositorioGenericoLista<T> implements RepositorioGenerico<T> {
    private final List<T> lista;

    public RepositorioGenericoLista() {
        this.lista = new ArrayList<>();
    }

    @Override
    public void crear(T entidad) {
        this.lista.add(entidad);
    }

    @Override
    public void borrarPorId(Integer id) {
        this.lista.remove(id);
    }

    @Override
    public void actualizar(T entidad) {
        this.comprobarExisteEntidadEnLista(entidad);
        this.lista.add(this.lista.indexOf(entidad), entidad);
    }

    @Override
    public List<T> verTodo() {
        return this.lista;
    }

    @Override
    public Optional<T> buscarPorId(int id) {
        return Optional.ofNullable(this.lista.get(id));
    }

    protected void comprobarExisteEntidadEnLista(T entidad) {
        if (!lista.contains(entidad)) {
            throw new RuntimeException("La entidad no existe en la lista" + entidad);
        }
    }

    protected Integer getId(T entidad) {
        this.comprobarExisteEntidadEnLista(entidad);
        return this.lista.indexOf(entidad);
    }
}
