package upm;


public class User {
    private String nombre;
    private int edad;
    private int movil;
    private String contrasena;
    private static final int EDAD_MIN = 14;
    private static final int EDAD_MAX = 100;
    private static final int CONTRASENA_MIN = 3;

    public User(){
        this(null,0,0, "0");
    }
    public User(String nombre,int edad, int movil,String contrasena){
        this.nombre=nombre;
        this.edad=edad;
        this.movil=movil;
        this.contrasena=contrasena;


    }
}
