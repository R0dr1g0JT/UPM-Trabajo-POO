package upm.aplicacion.datos.modelos;

public class Cine extends Actividad {
    private static final String TIPO = "CINE";
    private static final int EDAD_MAX_DESCUENTO = 21;
    private static final float DESCUENTO = 0.5f;

    public Cine(String nombre, String descripcion, int duracion, float coste) {
        this(nombre, descripcion, duracion, coste, Integer.MAX_VALUE);
    }

    public Cine(String nombre, String descripcion, int duracion, float coste, int aforo) {
        super(nombre, descripcion, duracion, coste, aforo);
    }

    @Override
    protected float comprobarPrecioConDescuento(int edad) {
        float precio = super.getCoste();
        if (edad <= EDAD_MAX_DESCUENTO) {
            precio *= DESCUENTO;
        }
        return precio;
    }

    @Override
    public String getTIPO() {
        return TIPO;
    }

    @Override
    public String toString() {
        return super.toString() + "Cine{tipo=" + TIPO + "}";
    }

}
