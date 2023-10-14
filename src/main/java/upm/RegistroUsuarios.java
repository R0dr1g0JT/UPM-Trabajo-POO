package upm;

import java.util.ArrayList;
import java.util.List;

public class RegistroUsuarios {

    private List<Usuario> registroUsuarios;

    public RegistroUsuarios() {
        this(new ArrayList<>());
    }

    public RegistroUsuarios(List<Usuario> registroUsuarios) {
        this.registroUsuarios = registroUsuarios;
    }

    public void crearUsuario(String nombre, int edad, int movil, String contrasena) {
        if (!this.comprobarNombreRepetido(nombre) && !this.comprobarMovilRepetido(movil)) {
            Usuario usuario = new Usuario(nombre, edad, movil, contrasena);
            this.registroUsuarios.add(usuario);
        }
    }

    private boolean comprobarNombreRepetido(String nombre) {
        boolean encontrado = false;
        for (int contador = 0; contador < this.registroUsuarios.size() && !encontrado; contador++) {
            if (this.registroUsuarios.get(contador).getNombre().equalsIgnoreCase(nombre)) {
                encontrado = true;
            }
        }
        return encontrado;
    }

    private boolean comprobarMovilRepetido(int movil) {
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
