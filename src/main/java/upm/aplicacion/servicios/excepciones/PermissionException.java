package upm.aplicacion.servicios.excepciones;

public class PermissionException extends RuntimeException {
    private static final String DESCRIPCION = "Permission Exception. No se tienen permisos suficientes.";

    public PermissionException(String detalle) {
        super(DESCRIPCION + "  " + detalle);
    }
}
