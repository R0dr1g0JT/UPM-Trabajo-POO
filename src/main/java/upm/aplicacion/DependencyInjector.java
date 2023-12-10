package upm.aplicacion;

import upm.aplicacion.consola.CommandLineInterface;
import upm.aplicacion.consola.ErrorHandler;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.ActualizarUsuario;
import upm.aplicacion.consola.commands.CrearUsuario;
import upm.aplicacion.datos.repositorios.AplicacionSeeder;
import upm.aplicacion.datos.repositorios.RepositorioActividad;
import upm.aplicacion.datos.repositorios.RepositorioPlan;
import upm.aplicacion.datos.repositorios.RepositorioUsuario;
import upm.aplicacion.datos.repositorios.repositorios_mapa.RepositorioActividadMapa;
import upm.aplicacion.datos.repositorios.repositorios_mapa.RepositorioPlanMapa;
import upm.aplicacion.datos.repositorios.repositorios_mapa.RepositorioUsuarioMapa;
import upm.aplicacion.servicios.ServicioActividad;
import upm.aplicacion.servicios.ServicioPlan;
import upm.aplicacion.servicios.ServicioUsuario;

public class DependencyInjector {
    private static final DependencyInjector dependencyInjector = new DependencyInjector();
    private final ErrorHandler errorHandler;
    private final View view;
    private final RepositorioUsuario repositorioUsuario;
    private final RepositorioPlan repositorioPlan;
    private final RepositorioActividad repositorioActividad;
    private final ServicioUsuario servicioUsuario;
    private final ServicioPlan servicioPlan;
    private final ServicioActividad servicioActividad;

    private final AplicacionSeeder aplicacionSeeder;

    private DependencyInjector() {
        this.view = new View();

        this.repositorioUsuario = new RepositorioUsuarioMapa();
        this.repositorioActividad = new RepositorioActividadMapa();
        this.repositorioPlan = new RepositorioPlanMapa();

        this.servicioUsuario = new ServicioUsuario(this.repositorioUsuario,this.repositorioPlan);
        this.servicioActividad = new ServicioActividad(this.repositorioActividad);
        this.servicioPlan = new ServicioPlan(this.repositorioPlan,this.repositorioUsuario,this.repositorioActividad);

        CommandLineInterface commandLineInterface = new CommandLineInterface(this.view);
        commandLineInterface.add(new CrearUsuario(this.servicioUsuario, this.view));
        commandLineInterface.add(new ActualizarUsuario(this.servicioUsuario, this.view));



        this.errorHandler = new ErrorHandler(commandLineInterface, this.view);

        this.aplicacionSeeder = new AplicacionSeeder();

        this.aplicacionSeeder.seed(); //TODO only develop
    }

    public static DependencyInjector getDependencyInjector() {
        return dependencyInjector;
    }

    public void run() {
        this.errorHandler.handlesErrors();
    }

    public ErrorHandler getErrorHandler() {
        return this.errorHandler;
    }

    public View getView() {
        return this.view;
    }

    public RepositorioUsuario getRepositorioUsuario() {
        return this.repositorioUsuario;
    }

    public RepositorioPlan getRepositorioPlan() {
        return this.repositorioPlan;
    }

    public RepositorioActividad getRepositorioActividad() {
        return this.repositorioActividad;
    }

    public ServicioUsuario getServicioUsuario() {
        return this.servicioUsuario;
    }

    public ServicioPlan getServicioPlan() {
        return this.servicioPlan;
    }

    public ServicioActividad getServicioActividad() {
        return this.servicioActividad;
    }

    public AplicacionSeeder getAplicacionSeeder() {
        return this.aplicacionSeeder;
    }
}

