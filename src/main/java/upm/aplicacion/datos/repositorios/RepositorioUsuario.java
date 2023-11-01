package upm.aplicacion.datos.repositorios;

import upm.aplicacion.datos.modelos.Usuario;

import java.util.ArrayList;
import java.util.List;

public class RepositorioUsuario {

    private List<Usuario> registroUsuarios;


    public RepositorioUsuario() {
        this(new ArrayList<>());
    }

    public RepositorioUsuario(List<Usuario> registroUsuarios) {
        this.registroUsuarios = registroUsuarios;
    }

    public void anadirUsuarioAlRegistro(Usuario usuario) {
        Usuario nuevo = this.buscarUsuarioPorNombre(usuario.getNombre());
        if (nuevo == null && !this.isMovilRepetido(usuario.getMovil())) {
            this.registroUsuarios.add(usuario);
        }
    }

    public void iniciarSesion(String nombre, String contrasena) {
        Usuario usuario = this.buscarUsuarioPorNombre(nombre);
        if (usuario != null && usuario.getContrasena().equals(contrasena)) {
            usuario.login(nombre, contrasena);

        }
    }

    public void abandonarSesion(Usuario usuario) {
        if (registroUsuarios.contains(usuario))
            usuario.logout();
    }

    private Usuario buscarUsuarioPorNombre(String nombre) {
        Usuario buscado = null;
        boolean encontrado = false;
        for (int contador = 0; contador < this.registroUsuarios.size() && !encontrado; contador++) {
            if (this.registroUsuarios.get(contador).getNombre().equals(nombre)) {
                buscado = registroUsuarios.get(contador);
                encontrado = true;
            }
        }
        return buscado;
    }

    private boolean isMovilRepetido(int movil) {
        boolean encontrado = false;
        for (int contador = 0; contador < this.registroUsuarios.size() && !encontrado; contador++) {
            if (this.registroUsuarios.get(contador).getMovil() == movil) {
                encontrado = true;
            }
        }
        return encontrado;
    }

    public List<Usuario> getRegistro() {
        return this.registroUsuarios;
    }

    public String toString() {
        return "RegistroUsuarios{" +
                "registroUsuarios=" + registroUsuarios +
                '}';
    }
}
