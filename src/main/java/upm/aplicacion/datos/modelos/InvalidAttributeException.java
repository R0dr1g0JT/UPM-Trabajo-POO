package upm.aplicacion.datos.modelos;

public class InvalidAttributeException extends RuntimeException {
    private static final String DESCRIPCION = "Invalid Attribute Exception. El valor del atributo no está en el rango permitido.";

    public InvalidAttributeException(String detail) {
        super(DESCRIPCION + "  " + detail);
    }

}
