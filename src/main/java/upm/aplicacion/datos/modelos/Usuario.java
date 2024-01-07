package upm.aplicacion.datos.modelos;


import java.util.Locale;

public class Usuario {
    private static final int EDAD_MIN = 14;
    private static final int EDAD_MAX = 100;
    private static final int CONTRASENA_MIN = 3;
    private String nombre;
    private int movil;
    private int edad;
    private String contrasena;
    private Integer id;

    public static Builder builder() {
        return new Builder();
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getMovil() {
        return this.movil;
    }

    public void setMovil(Integer movil) {
        if(movil == null){
            throw new InvalidAttributeException("El movil no puede ser null");
        }
        this.movil = movil;
    }

    public int getEdad() {
        return this.edad;
    }

    public void setEdad(Integer edad) {
        if(edad == null){
            throw new InvalidAttributeException("La edad no puede ser null");
        }
        if ((edad < EDAD_MIN) || (edad > EDAD_MAX)) {
            throw new InvalidAttributeException("La edad no esta en el rango [14,100] " + edad);
        }
        this.edad = edad;
    }

    public String getContrasena() {
        return this.contrasena;
    }

    public void setContrasena(String contrasena) {
        if(contrasena == null){
            throw new InvalidAttributeException("La contraseña no puede ser null");
        }
        if (contrasena.length() < CONTRASENA_MIN) {
            throw new InvalidAttributeException("La longitud de la contraseña es inferior a 3 " + contrasena);
        }
        this.contrasena = contrasena;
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

    public static class Builder {
        private final Usuario usuario;

        public Builder(){
            this.usuario = new Usuario();
        }

        public Builder nombre(String nombre){
            this.usuario.nombre = nombre;
            return this;
        }

        public Builder movil(Integer movil){
            this.usuario.setMovil(movil);
            return this;
        }

        public Builder edad(Integer edad){
            this.usuario.setEdad(edad);
            return this;
        }

        public Builder contrasena(String contrasena){
            this.usuario.setContrasena(contrasena);
            return this;
        }

        public Usuario build(){
            return this.usuario;
        }

    }
}

