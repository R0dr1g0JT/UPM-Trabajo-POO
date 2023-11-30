package upm.aplicacion.datos.modelos;

public class Generica extends Actividad {
    private static final String TIPO = "GENERICA";

    public Generica(String nombre, String descripcion, Integer duracion, Float coste) {
        this(nombre, descripcion, duracion, coste, null);
    }

    public Generica(String nombre, String descripcion, Integer duracion, Float coste, Integer aforo) {
        super(nombre, descripcion, duracion, coste, aforo);
    }

    @Override
    protected float comprobarPrecioConDescuento(int edad) {
        return super.getCoste();
    }

    @Override
    public String getTIPO() {
        return TIPO;
    }

    @Override
    public String toString() {
        return super.toString() + "Generica{tipo=" + TIPO + "}";
    }


}
