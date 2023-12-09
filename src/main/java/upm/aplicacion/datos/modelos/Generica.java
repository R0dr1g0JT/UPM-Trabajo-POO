package upm.aplicacion.datos.modelos;

public class Generica extends Actividad {

    public Generica(String nombre, String descripcion, Integer duracion, Float coste) {
        this(nombre, descripcion, duracion, coste, null);
    }

    public Generica(String nombre, String descripcion, Integer duracion, Float coste, Integer aforo) {
        super(nombre, descripcion, duracion, coste, aforo);
    }

    @Override
    protected float calcularPrecioConDescuento(int edad) {
        return super.getCoste();
    }

}
