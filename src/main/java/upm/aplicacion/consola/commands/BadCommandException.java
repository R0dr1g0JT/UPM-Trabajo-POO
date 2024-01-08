package upm.aplicacion.consola.commands;

public class BadCommandException extends RuntimeException {
    private static final String DESCRIPCION = "Bad Command Exception. El número o tipo de parámetros es incorrecto.";

    public BadCommandException(String detalle) {
        super(DESCRIPCION + "  " + detalle);
    }

}
