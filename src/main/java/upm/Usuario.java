package upm;


public class Usuario {
    private static final int EDAD_MIN = 14;
    private static final int EDAD_MAX = 100;
    private static final int CONTRASENA_MIN = 3;
    private final String nombre;
    private final int movil;
    private int edad;
    private String contrasena;
    private boolean login;


    public Usuario(String nombre, int edad, int movil, String contrasena) {
        this.nombre = nombre;
        this.edad = this.comprobarEdad(edad);
        this.movil = movil;
        this.contrasena = this.comprobarContrasena(contrasena);
        this.login = false;
    }

    private int comprobarEdad(int edad) {
        if ((edad < EDAD_MIN) || (edad > EDAD_MAX)) {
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

    public void login(String nombre, String contrasena) {
        if (this.nombre.equals(nombre) && this.contrasena.equals(contrasena)) {
            this.login = true;
        }

    }

    public void logout() {
        this.login = false;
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

    public void setEdad(int edad) {
        this.edad = this.comprobarEdad(edad);
    }

    public String getContrasena() {
        return this.contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = this.comprobarContrasena(contrasena);
    }

    public boolean isLogin() {
        return this.login;
    }

    public String toString() {
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", movil=" + movil +
                ", edad=" + edad +
                ", contrasena='" + contrasena + '\'' +
                ", login=" + login +
                '}';
    }
}

