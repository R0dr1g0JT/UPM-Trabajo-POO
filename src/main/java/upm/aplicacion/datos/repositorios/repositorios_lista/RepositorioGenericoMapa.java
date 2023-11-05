package upm.aplicacion.datos.repositorios.repositorios_lista;

import upm.aplicacion.datos.repositorios.RepositorioGenerico;

import java.util.*;

public abstract class RepositorioGenericoMapa<T> implements RepositorioGenerico<T> {
    private final Map<Integer, T> mapa;
    private int id;

    public RepositorioGenericoMapa() {
        this.mapa = new HashMap<>();
        this.id = 1;
    }

    @Override
    public void crear(T entidad) {
        this.setId(entidad, this.id);
        this.mapa.put(this.id, entidad);
        this.id++;
    }

    @Override
    public void borrarPorId(Integer id) {
        this.mapa.remove(id);
    }

    @Override
    public void actualizar(T entidad) {
        if (this.getId(entidad) == null) {
            throw new RuntimeException("La entidad no existe en la lista" + entidad);
        }
        this.mapa.put(this.getId(entidad), entidad);
    }

    @Override
    public List<T> verTodo() {
        return new ArrayList<>(mapa.values());
    }

    @Override
    public Optional<T> buscarPorId(int id) {
        return Optional.ofNullable(this.mapa.get(id));
    }

    protected abstract Integer getId(T entidad);

    protected abstract void setId(T entity, Integer id);
}
