package upm;

import java.util.ArrayList;
import java.util.List;

public class RegistroUsuarios {

    private List<Usuario> registro;

    public RegistroUsuarios(){
        this.registro = new ArrayList<>();
    }
    public RegistroUsuarios(List<Usuario> lista){
        this.registro = lista;
    }

    public void crearUsuario(String nombre, int edad, int movil, String contrasena){
        if(!repetirNombre(nombre) && !repetirMovil(movil)) {
            Usuario usuario = new Usuario(nombre, edad, movil, contrasena);
            registro.add(usuario);
        }
    }

    private boolean repetirNombre(String nombre){
        boolean encontrado = false;
        for(int i=0;i<registro.size() && !encontrado;i++){
            if(registro.get(i).getNombre().equalsIgnoreCase(nombre)){
                encontrado = true;
            }
        }
        return encontrado;
    }

    private boolean repetirMovil(int movil){
        boolean encontrado = false;
        for(int i=0;i<registro.size() && !encontrado;i++){
            if(registro.get(i).getMovil() == movil){
                encontrado = true;
            }
        }
        return encontrado;
    }

    public List<Usuario> getRegistro() {
        return registro;
    }

    public String toString() {
        return "RegistroUsuarios{" +
                "registro=" + registro +
                '}';
    }
}
