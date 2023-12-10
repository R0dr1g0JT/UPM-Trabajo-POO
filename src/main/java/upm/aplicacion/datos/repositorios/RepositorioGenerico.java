package upm.aplicacion.datos.repositorios;

import java.util.List;
import java.util.Optional;

public interface RepositorioGenerico<T> {
    T crear(T entidad);

    void borrarPorId(Integer id);

    T actualizar(T entidad);

    List<T> verTodo();

    Optional<T> leer(int id);
}
