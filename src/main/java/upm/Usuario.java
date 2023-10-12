package upm;


import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nombre;
    private int edad;
    private String movil;
    private String contrasena;
    private List<Actividad> actividades;
    private static final int EDAD_MIN = 14;
    private static final int EDAD_MAX = 100;
    private static final int CONTRASENA_MIN = 3;


    public Usuario(String nombre, int edad, String movil, String contrasena) {
        this.nombre = nombre;
        this.edad = comprobarEdad(edad);
        this.movil = movil;
        this.contrasena = comprobarContrasena(contrasena);
        this.actividades = new ArrayList<>();
    }

    private int comprobarEdad(int edad) {
        if ((edad < EDAD_MIN) || (EDAD_MAX > edad)) {
            edad = EDAD_MIN;
        }
        return edad;

    }

    private String comprobarContrasena(String contrasena) {
        if (contrasena.length() < CONTRASENA_MIN) {
            contrasena = "000";
        }
        return contrasena;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getMovil() {
        return movil;
    }

    public String getContrasena() {
        return contrasena;
    }

    public List<Actividad> getActividades() {
        return actividades;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = comprobarEdad(edad);
    }

    public void setMovil(String movil) {
        this.movil = movil;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = comprobarContrasena(contrasena);
    }

    public String toString() {
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", movil='" + movil + '\'' +
                ", contrasena='" + contrasena + '\'' +
                '}';
    }
}
