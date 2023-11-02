package upm.aplicacion.datos.repositorios;

import java.util.List;
import java.util.Optional;

public interface RepositorioGenerico<T> {
    void crear(T entidad);

    void borrar(T entidad);

    List<T> verTodo();

    Optional<T> buscarPorId(int id);

    Integer getId(T entidad);
}
