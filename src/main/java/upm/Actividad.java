package upm;

public class Actividad {
    private final String tipo;
    private final String nombre;
    private final String descripcion;
    private final int duracion;
    private final float coste;
    private final Integer aforo;
    private static final Integer VAlOR_MIN = 0;
    private static final float DESCUENTO_UNO = 0.5f;
    private static final float DESCUENTO_DOS = 0.3f;
    private static final int EDAD_MAX_UNO = 25;
    private static final int EDAD_MAX_DOS = 21;
    private static final int EDAD_MIN = 65;
    private static final String TIPO_UNO = "TEATRO";
    private static final String TIPO_DOS = "CINE";
    private static final String TIPO_TRES = "GENERICA";


    public Actividad(String tipo, String nombre, String descripcion, int duracion, Float coste) {
        this(tipo, nombre, descripcion, duracion, coste, Integer.MAX_VALUE);
    }

    public Actividad(String tipo, String nombre, String descripcion, int duracion, Float coste, Integer aforo) {
        this.tipo = comprobarTipo(tipo);
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracion = comprobarNumNegativo(duracion);
        this.coste = comprobarNumNegativo(coste);
        this.aforo = comprobarNumNegativo(aforo);
    }

    private int comprobarNumNegativo(Integer valor) {
        if (valor < VAlOR_MIN) {
            valor = -valor;
        }
        return valor;
    }

    private float comprobarNumNegativo(Float valor) {
        if (valor < VAlOR_MIN) {
            valor = -valor;
        }
        return valor;
    }

    private String comprobarTipo(String tipo) {
        if (tipo.equalsIgnoreCase(TIPO_UNO) || tipo.equalsIgnoreCase(TIPO_DOS) || tipo.equalsIgnoreCase(TIPO_TRES)) {
            return tipo.toUpperCase();
        } else {
            return "ERROR_DE_NOMBRE";
        }
    }

    public Float realizarPrecioConDescuento(int edad) {
        float precio = this.coste;
        if (this.tipo.equals(TIPO_UNO)) {
            if (edad <= EDAD_MAX_UNO) {
                precio *= DESCUENTO_UNO;
            } else {
                if (edad >= EDAD_MIN) {
                    precio *= DESCUENTO_DOS;
                }
            }
        } else {
            if (this.tipo.equals(TIPO_DOS) && edad <= EDAD_MAX_DOS) {
                precio *= DESCUENTO_UNO;
            }
        }
        return precio;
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
