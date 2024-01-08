package upm.aplicacion.servicios.excepciones;

public class NotFoundException extends RuntimeException {
    private static final String DESCRIPCION = "Not Found Exception. El objeto no existe.";

    public NotFoundException(String detalle) {
        super(DESCRIPCION + "  " + detalle);
    }
}
