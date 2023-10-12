package upm;

public class Actividad {
    private final String tipo;
    private final String nombre;
    private final String descripcion;
    private final Integer duracion;
    private final Float coste;
    private final Integer aforo;
    private static final Integer VAlOR_MIN = 0;
    private static final float DESCUENTO_UNO = 0.5f;
    private static final float DESCUENTO_DOS = 0.3f;
    private static final int EDAD_MAX_UNO = 25;
    private static final int EDAD_MAX_DOS = 21;
    private static final int EDAD_MIN = 65;
    private static final String TEATRO = "TEATRO";
    private static final String CINE = "CINE";
    private static final String GENERICA = "GENERICA";

    public Actividad() {
        this(null, null, null, null, null, null);
    }

    public Actividad(String tipo, String nombre, String descripcion, Integer duracion, Float coste) {
        this(tipo, nombre, descripcion, duracion, coste, Integer.MAX_VALUE);
    }

    public Actividad(String tipo, String nombre, String descripcion, Integer duracion, Float coste, Integer aforo) {
        this.tipo = comprobarTipo(tipo);
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracion = comprobarNumNegativo(duracion);
        this.coste = comprobarNumNegativo(coste);
        this.aforo = comprobarNumNegativo(aforo);

    }

    private Integer comprobarNumNegativo(Integer valor) {
        if (valor < VAlOR_MIN) {
            valor = -valor;
        }
        return valor;
    }

    private Float comprobarNumNegativo(Float valor) {
        if (valor < VAlOR_MIN) {
            valor = -valor;
        }
        return valor;
    }

    private String comprobarTipo(String tipo) {
        if (tipo.equalsIgnoreCase(TEATRO) || tipo.equalsIgnoreCase(CINE) || tipo.equalsIgnoreCase(GENERICA)) {
            return tipo.toUpperCase();
        } else {
            return "ERROR_DE_NOMBRE";
        }
    }

    public Float realizarPrecioConDescuento() {
        return 0f;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public Float getCoste() {
        return coste;
    }

    public Integer getAforo() {
        return aforo;
    }

    public String toString() {
        return "Actividad{" +
                "tipo='" + tipo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", duracion=" + duracion +
                ", coste=" + coste +
                ", aforo=" + aforo +
                '}';
    }
}
