package upm;

import java.util.ArrayList;
import java.util.List;

public class RegistroUsuarios {

    private List<Usuario> lista;

    public RegistroUsuarios() {
        this(new ArrayList<>());
    }

    public RegistroUsuarios(List<Usuario> lista) {
        this.lista = lista;
    }

    public void crearUsuario(String nombre, int edad, int movil, String contrasena) {
        if (!comprobarNombreRepetido(nombre) && !repetirMovil(movil)) {
            Usuario usuario = new Usuario(nombre, edad, movil, contrasena);
            lista.add(usuario);
        }
    }

    private boolean comprobarNombreRepetido(String nombre) {
        boolean encontrado = false;
        for (int i = 0; i < lista.size() && !encontrado; i++) {
            if (lista.get(i).getNombre().equalsIgnoreCase(nombre)) {
                encontrado = true;
            }
        }
        return encontrado;
    }

    private boolean repetirMovil(int movil) {
        boolean encontrado = false;
        for (int i = 0; i < lista.size() && !encontrado; i++) {
            if (lista.get(i).getMovil() == movil) {
                encontrado = true;
            }
        }
        return encontrado;
    }

    public List<Usuario> getRegistro() {
        return lista;
    }

    public String toString() {
        return "RegistroUsuarios{" +
                "lista=" + lista +
                '}';
    }
}
