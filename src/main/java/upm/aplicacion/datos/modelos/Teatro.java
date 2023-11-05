package upm.aplicacion.datos.modelos;

public class Teatro extends Actividad {
    private static final String TIPO = "TEATRO";
    private static final int EDAD_MAX = 25;
    private static final int EDAD_MIN = 65;
    private static final float DESCUENTO_UNO = 0.5f;
    private static final float DESCUENTO_DOS = 0.3f;

    public Teatro(String nombre, String descripcion, int duracion, float coste) {
        this(nombre, descripcion, duracion, coste, Integer.MAX_VALUE);
    }

    public Teatro(String nombre, String descripcion, int duracion, float coste, int aforo) {
        super(nombre, descripcion, duracion, coste, aforo);
    }

    @Override
    protected float comprobarPrecioConDescuento(int edad) {
        float precio = super.getCoste();
        if (edad <= EDAD_MAX) {
            precio *= DESCUENTO_UNO;
        } else {
            if (edad >= EDAD_MIN) {
                precio *= DESCUENTO_DOS;
            }
        }
        return precio;
    }

    @Override
    public String getTIPO() {
        return TIPO;
    }

    @Override
    public String toString() {
        return super.toString() + "Teatro{tipo=" + TIPO + "}";
    }
}
