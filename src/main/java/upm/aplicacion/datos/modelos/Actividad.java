package upm.aplicacion.datos.modelos;

public abstract class Actividad {
    private static final int VAlOR_MIN = 0;
    private final String nombre;
    private final String descripcion;
    private final Integer aforo;
    private final Integer duracion;
    private final Float coste;
    private Integer id;


    public Actividad(String nombre, String descripcion, Integer duracion, Float coste) {
        this(nombre, descripcion, duracion, coste, null);
    }

    public Actividad(String nombre, String descripcion, Integer duracion, Float coste, Integer aforo) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracion = this.comprobarNumNegativo(duracion);
        this.coste = this.comprobarNumNegativo(coste);
        this.aforo = this.comprobarNumNegativo(aforo);
        this.id = null;
    }

    private Float comprobarNumNegativo(Float valor) {
        if (valor!= null && valor < VAlOR_MIN) {
            throw new RuntimeException("El valor decimal introducido no puede ser negativo" + valor);
        }
        return valor;
    }

    private Integer comprobarNumNegativo(Integer valor) {
        if (valor!= null && valor < VAlOR_MIN) {
            throw new RuntimeException("El valor entero introducido no puede ser negativo" + valor);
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

    public Integer getDuracion() {
        return this.duracion;
    }

    public Float getCoste() {
        return this.coste;
    }

    public Integer getAforo() {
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
