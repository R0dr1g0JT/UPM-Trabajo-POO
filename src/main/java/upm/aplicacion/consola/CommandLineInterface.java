package upm.aplicacion.consola;

import upm.aplicacion.datos.modelos.Usuario;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class CommandLineInterface {
    public static final String DELIMITER_COLON_OR_RETURN = "[:,\\r\\n]";
    private static final String EXIT_NAME = "exit";
    private static final String EXIT_HELP = ": termina la ejecución.";
    private static final String HELP_NAME = "help";
    private static final String HELP_HELP = ": muestra la ayuda.";
    private static final String CREAR_USUARIO = "crear-usuario";
    private static final String CREAR_USUARIO_HELP = ":<nombre>;<edad>;<movil>;<contraseña> Se crea un usuario";
    private static final String LOGIN = "login";
    private static final String LOGIN_HELP = ":<nombre>;<contraseña> Te permite iniciar sesion en la aplicacion";
    private static final String LOGOUT = "logout";


    private final Map<String, Command> commands;
    private final View view;
    private final RepositorioUsuario repositorioUsuario;
    private Usuario usuario;

    public CommandLineInterface(RepositorioUsuario repositorioUsuario, View view) {
        this.commands = new HashMap<>();
        this.view = view;
        this.repositorioUsuario = repositorioUsuario;
        this.usuario = null;
    }

    public void add(Command command) {
        this.commands.put(command.name(), command);
    }

    public boolean runCommands() {
        Scanner scanner = new Scanner(System.in).useDelimiter(DELIMITER_COLON_OR_RETURN);
        boolean exit;
        do {
            if (this.usuario == null)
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
                this.commands.get(CREAR_USUARIO).execute(scanner.next().split(";"));
                break;
            case LOGIN:
                values = scanner.next().split(";");
                if (values.length != 2) {
                    throw new RuntimeException("El numero o tipo parámetros es incorrecto");
                }
                Optional<Usuario> login = this.repositorioUsuario.buscarPorNombre(values[0]);
                if (login.isEmpty() || !login.get().getContrasena().equals(values[1])) {
                    throw new RuntimeException("Uno de los datos es incorrecto");
                }
                this.usuario = login.get();
                break;
            case EXIT_NAME:
                exit = true;
                break;
            case HELP_NAME:
                System.out.println(HELP_NAME + HELP_HELP);
                System.out.println(EXIT_NAME + EXIT_HELP);
                System.out.println(CREAR_USUARIO + CREAR_USUARIO_HELP);
                System.out.println(LOGIN + LOGIN_HELP);
                break;
            default:
                throw new RuntimeException("El comando escrito no existe");
        }
        return exit;
    }

    private boolean runCommandLogin(Scanner scanner) {
        this.view.showCommandLogin(this.usuario.getNombre());
        String commandName = scanner.next();
        boolean exit = false;
        if (HELP_NAME.equals(commandName)) {
            this.help();
        } else if (EXIT_NAME.equals(commandName)) {
            exit = true;
        } else if (LOGOUT.equals(commandName)) {
            this.usuario = null;
        } else {
            if (this.commands.containsKey(commandName)) {
                String[] values = scanner.next().split(";");
                String[] scanLogin;
                if(values.length >= 1) {
                    scanLogin = new String[values.length + 1];
                    for (int i = 0; i < values.length; i++)
                        scanLogin[i + 1] = values[i];
                }
                else {
                    scanLogin = new String[1];
                    scanLogin[0] = String.valueOf(this.usuario.getId());
                }

                this.commands.get(commandName).execute(scanLogin);

            } else {
                throw new RuntimeException("Comando '" + commandName + "' no existe.");
            }
        }
        return exit;
    }

    private void help() {
        this.view.show(EXIT_NAME + EXIT_HELP);
        this.view.show(HELP_NAME + HELP_HELP);
        this.view.show(LOGIN + LOGIN_HELP);
        for (Command command : this.commands.values()) {
            this.view.show(command.help());
        }
    }

}

