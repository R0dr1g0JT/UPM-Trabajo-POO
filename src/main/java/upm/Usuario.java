package upm;


public class Usuario {
    private String nombre;
    private int edad;
    private String movil;
    private String contrasena;
    private static final int EDAD_MIN = 14;
    private static final int EDAD_MAX = 100;
    private static final int CONTRASENA_MIN = 3;

    public Usuario() {
        this(null, EDAD_MIN, null, null);
    }

    public Usuario(String nombre, int edad, String movil, String contrasena) {
        this.nombre = nombre;
        this.edad = edad;
        this.movil = movil;
        this.contrasena = contrasena;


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

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setMovil(String movil) {
        this.movil = movil;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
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
