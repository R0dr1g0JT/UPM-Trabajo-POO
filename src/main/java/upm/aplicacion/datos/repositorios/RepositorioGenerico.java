package upm.aplicacion.datos.repositorios;

import java.util.Optional;

public interface RepositorioGenerico<T> {
    void crear(T entidad);

    void borrar(T entidad);

    Optional<T> buscarPorId(int id);
}
