package upm.aplicacion.consola;

public class UnsupportedCommandException extends RuntimeException {
    private static final String DESCRIPCION = "Unsupported Command Exception. El comando pedido no existe.";

    public UnsupportedCommandException(String detail) {
        super(DESCRIPCION + "  " + detail);
    }

}
