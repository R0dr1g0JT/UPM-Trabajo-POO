package upm.aplicacion.datos.modelos;

public abstract class Actividad {
    private static final int VAlOR_MIN = 0;
    private final String nombre;
    private final String descripcion;
    private Integer aforo;
    private Integer duracion;
    private Float coste;
    private Integer id;


    public Actividad(String nombre, String descripcion, Integer duracion, Float coste, Integer aforo) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.setDuracion(duracion);
        this.setCoste(coste);
        this.setAforo(aforo);
        this.id = null;
    }

    protected abstract float calcularPrecioConDescuento(int edad);

    public String getNombre() {
        return this.nombre;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public Integer getDuracion() {
        return this.duracion;
    }

    public void setDuracion(Integer duracion) {
        if (duracion == null) {
            throw new InvalidAttributeException("La duración no puede ser null");
        }
        if (duracion < VAlOR_MIN) {
            throw new InvalidAttributeException("La duración no puede ser inferior al valor mínimo = " + VAlOR_MIN);
        }
        this.duracion = duracion;
    }

    public Float getCoste() {
        return this.coste;
    }

    public void setCoste(Float coste) {
        if (coste == null) {
            throw new InvalidAttributeException("El coste no puede ser null, como mínimo tiene que ser el valor mínimo = " + VAlOR_MIN);
        }
        if (coste < VAlOR_MIN) {
            throw new InvalidAttributeException("El coste no puede ser inferior al valor mínimo = " + VAlOR_MIN);
        }
        this.coste = coste;
    }

    public Integer getAforo() {
        return this.aforo;
    }

    public void setAforo(Integer aforo) {
        if (aforo != null && aforo < VAlOR_MIN) {
            throw new InvalidAttributeException("El aforo no puede ser inferioir al valor mínimo = " + VAlOR_MIN);
        }
        this.aforo = aforo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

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
