package upm.aplicacion.consola;

import upm.aplicacion.datos.modelos.Usuario;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CommandLineInterface {
    public static final String DELIMITER_COLON_OR_RETURN = "[:,\\r\\n]";
    private static final String EXIT_NAME = "exit";
    private static final String EXIT_HELP = ": termina la ejecución.";
    private static final String HELP_NAME = "help";
    private static final String HELP_HELP = ": muestra la ayuda.";
    private final Map<String, Command> commands;
    private final View view;
    private Usuario usuario;

    public CommandLineInterface(View view) {
        this.commands = new HashMap<>();
        this.view = view;
        this.usuario = null;
    }

    public void add(Command command) {
        this.commands.put(command.name(), command);
    }

    public boolean runCommands() {
        Scanner scanner = new Scanner(System.in).useDelimiter(DELIMITER_COLON_OR_RETURN);
        Usuario usuario = null;
        boolean exit;
        do {
            if(usuario == null)
                exit = runCommand(scanner, usuario);
            else
                exit = runCommand(scanner, usuario);
        } while (!exit);
        return true;
    }

    private boolean runCommand(Scanner scanner, Usuario usuario){
        this.view.showCommand();
        String commandName = scanner.next();
        boolean exit = false;
        return exit;
    }



    private boolean runCommandLogin(Scanner scanner, Usuario usuario) {
        this.view.showCommandLogin(usuario.getNombre());
        String commandName = scanner.next();
        boolean exit = false;
        if (HELP_NAME.equals(commandName)) {
            this.help();
        } else if (EXIT_NAME.equals(commandName)) {
            exit = true;
        } else {
            if (this.commands.containsKey(commandName)) {
                String[] scan = scanner.next().split(";");
                String[] scanLogin = new String[scan.length+1];
                scanLogin[0] = String.valueOf(usuario.getId());
                for(int i=0; i<scan.length; i++)
                    scanLogin[i+1] = scan[i];

                this.commands.get(commandName).execute(scanner.next().split(";"));

            } else {
                throw new RuntimeException("Comando '" + commandName + "' no existe.");
            }
        }
        return exit;
    }

    private void help() {
        this.view.show(EXIT_NAME + EXIT_HELP);
        this.view.show(HELP_NAME + HELP_HELP);
        for (Command command : this.commands.values()) {
            this.view.show(command.help());
        }
    }

}

