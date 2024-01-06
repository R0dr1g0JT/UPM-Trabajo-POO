package upm.aplicacion.datos.modelos;


public class Usuario {
    private static final int EDAD_MIN = 14;
    private static final int EDAD_MAX = 100;
    private static final int CONTRASENA_MIN = 3;
    private final String nombre;
    private final int movil;
    private final int edad;
    private final String contrasena;
    private Integer id;

    public Usuario(String nombre, int edad, int movil, String contrasena) {
        this.nombre = nombre;
        this.edad = this.comprobarEdad(edad);
        this.movil = movil;
        this.contrasena = this.comprobarContrasena(contrasena);
        this.id = null;
    }

    private int comprobarEdad(int edad) {
        if ((edad < EDAD_MIN) || (edad > EDAD_MAX)) {
            throw new InvalidAttributeException("La edad no esta en el rango [14,100] " + edad);
        }
        return edad;
    }

    private String comprobarContrasena(String contrasena) {
        if (contrasena.length() < CONTRASENA_MIN) {
            throw new InvalidAttributeException("La longitud de la contraseña es inferior a 3 " + contrasena);
        }
        return contrasena;
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getMovil() {
        return this.movil;
    }

    public int getEdad() {
        return this.edad;
    }

    public String getContrasena() {
        return this.contrasena;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String toString() {
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", movil=" + movil +
                ", edad=" + edad +
                ", contrasena='" + contrasena + '\'' +
                ", id=" + id +
                '}';
    }

    public String toStringSinContrasena() {
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", movil=" + movil +
                ", edad=" + edad +
                ", id=" + id +
                '}';
    }

}

