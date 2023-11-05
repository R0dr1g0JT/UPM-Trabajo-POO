package upm.aplicacion.datos.modelos;

public abstract class Actividad {
    private static final int VAlOR_MIN = 0;
    private final String nombre;
    private final String descripcion;
    private final int aforo;
    private final int duracion;
    private final float coste;
    private Integer id;


    public Actividad(String nombre, String descripcion, int duracion, Float coste) {
        this(nombre, descripcion, duracion, coste, Integer.MAX_VALUE);
    }

    public Actividad(String nombre, String descripcion, int duracion, float coste, int aforo) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracion = (int) this.comprobarNumNegativo(duracion);
        this.coste = this.comprobarNumNegativo(coste);
        this.aforo = (int) this.comprobarNumNegativo(aforo);
        this.id = null;
    }

    private float comprobarNumNegativo(float valor) {
        if (valor < VAlOR_MIN) {
            throw new RuntimeException("El valor introducido no puede ser negativo" + valor);
        }
        return valor;
    }

    protected abstract float comprobarPrecioConDescuento(int edad);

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

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public abstract String getTIPO();

    public String toString() {
        return "Actividad{" +
                "nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", duracion=" + duracion +
                ", coste=" + coste +
                ", aforo=" + aforo +
                ", id=" + id +
                '}';
    }
}
