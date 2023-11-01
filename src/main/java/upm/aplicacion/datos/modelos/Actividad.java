package upm.aplicacion.datos.modelos;

public abstract class Actividad {
    private static final int VAlOR_MIN = 0;
    private static final float DESCUENTO_UNO = 0.5f;
    private static final float DESCUENTO_DOS = 0.3f;
    private static final int EDAD_MAX_UNO = 25;
    private static final int EDAD_MAX_DOS = 21;
    private static final int EDAD_MIN = 65;
    private static final String TIPO_UNO = "TEATRO";
    private static final String TIPO_DOS = "CINE";
    private static final String TIPO_TRES = "GENERICA";
    private final String nombre;
    private final String descripcion;
    private final int duracion;
    private final float coste;
    private final int aforo;


    public Actividad(String nombre, String descripcion, int duracion, Float coste) {
        this(nombre, descripcion, duracion, coste, Integer.MAX_VALUE);
    }

    public Actividad(String nombre, String descripcion, int duracion, float coste, int aforo) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracion = this.comprobarNumNegativo(duracion);
        this.coste = this.comprobarNumNegativo(coste);
        this.aforo = this.comprobarNumNegativo(aforo);
    }
    private int comprobarNumNegativo(int valor) {
        if (valor < VAlOR_MIN) {
            throw new RuntimeException("El valor introducido no puede ser negativo" + valor);
        }
        return valor;
    }
    private float comprobarNumNegativo(float valor) {
        if (valor < VAlOR_MIN) {
            throw new RuntimeException("El valor introducido no puede ser negativo" + valor);
        }
        return valor;
    }

    public abstract float comprobarPrecioConDescuento(int edad);


    public String getNombre() {
        return this.nombre;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public int getDuracion() {
        return this.duracion;
    }

    public float getCoste() {
        return this.coste;
    }

    public int getAforo() {
        return this.aforo;
    }

    public String toString() {
        return "Actividad{" +
                "nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", duracion=" + duracion +
                ", coste=" + coste +
                ", aforo=" + aforo +
                '}';
    }
}
