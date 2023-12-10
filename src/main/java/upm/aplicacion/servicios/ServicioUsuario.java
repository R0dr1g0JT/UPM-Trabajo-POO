package upm.aplicacion.servicios;

import upm.aplicacion.datos.modelos.Plan;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioPlan;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ServicioUsuario {
    private final RepositorioUsuario repositorioUsuario;
    private final RepositorioPlan repositorioPlan;

    public ServicioUsuario(RepositorioUsuario repositorioUsuario, RepositorioPlan repositorioPlan) {
        this.repositorioUsuario = repositorioUsuario;
        this.repositorioPlan = repositorioPlan;
    }

    public Usuario crear(Usuario usuario) {
        if (this.repositorioUsuario.buscarPorMovil(usuario.getMovil()).isPresent() || this.repositorioUsuario.buscarPorNombre(usuario.getNombre()).isPresent()) {
            throw new RuntimeException("El nombre o móvil ya existen, son únicos" + usuario.getNombre() + usuario.getMovil());
        }
        return this.repositorioUsuario.crear(usuario);
    }

    public Usuario actualizar(Usuario usuario) {
        Usuario usuarioActualizado = this.repositorioUsuario.leer(usuario.getId()).orElseThrow(()
                -> new IllegalArgumentException("El usuario con ese id no existe, por tanto no se puede actualizar" + usuario));
        return this.repositorioUsuario.actualizar(usuarioActualizado);
    }

    public void borrarPorId(Integer idUsuario, String contrasena) {
        Usuario usuario = this.repositorioUsuario.leer(idUsuario).orElseThrow(()
                -> new IllegalArgumentException("La actividad con ese id no existe, por tanto no se puede borrar" + idUsuario));
        if (!usuario.getContrasena().equals(contrasena)) {
            throw new RuntimeException("La contrasena para borrar el usuario no coincide");
        }
        this.repositorioUsuario.borrarPorId(idUsuario);
    }

    public List<Usuario> buscarUsuariosEnPlanesMayoresADuracionYNumActividades(int duracionMin, int numActividadesMin){
        List<Usuario> usuarios = new ArrayList<>();
        for (Plan plan : this.repositorioPlan.verTodo())
            if((plan.calcularTiempoTotalEnMinutos() > duracionMin) && (plan.getActividades().size() > numActividadesMin))
                for(Usuario usuario : plan.getParticipantes())
                    if(!usuarios.contains(usuario))
                        usuarios.add(usuario);
        return usuarios;
    }
}
