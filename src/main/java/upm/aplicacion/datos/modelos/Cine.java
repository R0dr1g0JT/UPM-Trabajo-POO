package upm.aplicacion.datos.modelos;

public class Cine extends Actividad {
    private static final int EDAD_MAX_DESCUENTO = 21;
    private static final float DESCUENTO = 0.5f;

    public Cine(String nombre, String descripcion, Integer duracion, Float coste) {
        this(nombre, descripcion, duracion, coste, null);
    }

    public Cine(String nombre, String descripcion, Integer duracion, Float coste, Integer aforo) {
        super(nombre, descripcion, duracion, coste, aforo);
    }

    @Override
    protected float calcularPrecioConDescuento(int edad) {
        float precio = super.getCoste();
        if (edad <= EDAD_MAX_DESCUENTO) {
            precio *= DESCUENTO;
        }
        return precio;
    }
}
