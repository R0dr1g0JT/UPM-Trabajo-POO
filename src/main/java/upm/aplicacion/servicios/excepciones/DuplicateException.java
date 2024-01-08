package upm.aplicacion.servicios.excepciones;

public class DuplicateException extends RuntimeException {
    private static final String DESCRIPCION = "Duplicate Exception. El valor del atributo debería de ser único.";

    public DuplicateException(String detalle) {
        super(DESCRIPCION + "  " + detalle);
    }
}
