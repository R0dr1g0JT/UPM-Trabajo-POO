package upm.aplicacion.consola;

public interface Command {
    void execute(String[] values);

    String name();

    String help();
}
