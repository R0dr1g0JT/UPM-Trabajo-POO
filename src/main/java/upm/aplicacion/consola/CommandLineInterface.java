package upm.aplicacion.consola;

import upm.aplicacion.consola.commands.BadCommandException;
import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;
import upm.aplicacion.servicios.ServicioUsuario;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class CommandLineInterface {
    public static final String DELIMITER_COLON_OR_RETURN = "[:,\\r\\n]";
    private static final String EXIT_NAME = "exit";
    private static final String EXIT_HELP = ": Termina la ejecución.";
    private static final String HELP_NAME = "help";
    private static final String HELP_HELP = ": Muestra la ayuda.";
    private static final String CREAR_USUARIO = "crear-usuario";
    private static final String CREAR_USUARIO_HELP = ":<nombre>;<edad>;<móvil>;<contraseña> Se crea un usuario";
    private static final String LOGIN_NAME = "login";
    private static final String LOGIN_HELP = ":<nombre>;<contraseña> Te permite iniciar sesión en la aplicación";
    private static final String LOGOUT_NAME = "logout";
    private static final String LOGOUT_HELP = ": Te permite abandonar la sesión";


    private final Map<String, Command> commands;
    private final View view;
    private final ServicioUsuario servicioUsuario;
    private Usuario usuarioLogueado;

    public CommandLineInterface(ServicioUsuario servicioUsuario, View view) {
        this.commands = new HashMap<>();
        this.view = view;
        this.servicioUsuario = servicioUsuario;
        this.usuarioLogueado = null;
    }

    public void add(Command command) {
        this.commands.put(command.name(), command);
    }

    public boolean runCommands() {
        Scanner scanner = new Scanner(System.in).useDelimiter(DELIMITER_COLON_OR_RETURN);
        boolean exit;
        do {
            if (this.usuarioLogueado == null)
                exit = runCommandNotLogin(scanner);
            else
                exit = runCommandLogin(scanner);
        } while (!exit);
        return true;
    }

    private boolean runCommandNotLogin(Scanner scanner) {
        this.view.showCommand();
        String commandName = scanner.next();
        String[] values;
        boolean exit = false;
        switch (commandName) {
            case CREAR_USUARIO:
                this.commands.get(CREAR_USUARIO).execute(this.usuarioLogueado,scanner.next().split(";"));
                break;
            case LOGIN_NAME:
                values = scanner.next().split(";");
                if (values.length != 2) {
                    throw new BadCommandException("El numero o tipo parámetros es incorrecto");
                }
                Usuario login = this.servicioUsuario.buscarPorNombre(values[0]);
                if (!login.getContrasena().equals(values[1])) {
                    throw new BadCommandException("Uno de los datos es incorrecto");
                }
                this.usuarioLogueado = login;
                this.view.show("Para ejecutar los comandos '" + EXIT_NAME + "', '" + HELP_NAME + "' y '" + LOGOUT_NAME +
                        "' no es necesario escribir a continuación ':', pero para el resto es obligatorio ponerlo para que no salten errores");
                break;
            case EXIT_NAME:
                exit = true;
                break;
            case HELP_NAME:
                System.out.println(HELP_NAME + HELP_HELP);
                System.out.println(EXIT_NAME + EXIT_HELP);
                System.out.println(CREAR_USUARIO + CREAR_USUARIO_HELP);
                System.out.println(LOGIN_NAME + LOGIN_HELP);
                break;
            default:
                throw new UnsupportedCommandException("El comando escrito no existe");
        }
        return exit;
    }

    private boolean runCommandLogin(Scanner scanner) {
        this.view.showCommandLogin(this.usuarioLogueado.getNombre());
        String commandName = scanner.next();
        boolean exit = false;
        if (HELP_NAME.equals(commandName)) {
            this.help();
        } else if (EXIT_NAME.equals(commandName)) {
            exit = true;
        } else if (LOGOUT_NAME.equals(commandName)) {
            this.usuarioLogueado = null;
        } else {
            if (this.commands.containsKey(commandName)) {
                String[] values = scanner.next().split(";");
                this.commands.get(commandName).execute(this.usuarioLogueado, values);
            } else {
                throw new UnsupportedCommandException("Comando '" + commandName + "' no existe.");
            }
        }
        return exit;
    }

    private void help() {
        this.view.show(EXIT_NAME + EXIT_HELP);
        this.view.show(HELP_NAME + HELP_HELP);
        this.view.show(LOGOUT_NAME + LOGOUT_HELP);
        for (Command command : this.commands.values()) {
            this.view.show(command.help());
        }
    }

}

