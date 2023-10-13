package upm;

import java.time.LocalDateTime;
import java.util.List;

public class App {

    public static void main(String[] args) {
        System.out.println("Run App..");
        RegistroUsuarios registro = new RegistroUsuarios();
        registro.crearUsuario("Mario",3,545646,"567");
        registro.crearUsuario("Luigi",3,545,"7");
        System.out.println(registro.toString());


    }
}
