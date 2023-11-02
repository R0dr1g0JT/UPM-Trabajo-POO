package upm.aplicacion.datos.repositorios.repositorios_lista;

import upm.aplicacion.datos.repositorios.RepositorioGenerico;

import java.util.ArrayList;
import java.util.List;

public abstract class RepositorioGenericoLista<T> implements RepositorioGenerico<T>  {
    private List<T> lista;

    public RepositorioGenericoLista(){
        this.lista = new ArrayList<>();
    }

    public abstract void crear(T entidad);
    public abstract void borrar(T entidad);

    @Override
    public List<T> verTodo(){
        return this.lista;
    }
    @Override
    public Integer getId(T entidad){
        this.comprobarObjetoEnLista(entidad);
        return lista.indexOf(entidad);
    }

    private void comprobarObjetoEnLista(T entidad){
        if(!lista.contains(entidad)){
            throw new RuntimeException("El elemento seleccionado no existe en la lista" + entidad);
        }
    }
}
