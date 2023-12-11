package upm.aplicacion;

import upm.aplicacion.consola.CommandLineInterface;
import upm.aplicacion.consola.ErrorHandler;
import upm.aplicacion.consola.View;
import upm.aplicacion.consola.commands.actividad.BuscarActividadesMayoresQueAforoYCoste;
import upm.aplicacion.consola.commands.actividad.CalcularCosteMedioTodasActividades;
import upm.aplicacion.consola.commands.actividad.CrearActividad;
import upm.aplicacion.consola.commands.actividad.VerTodaActividad;
import upm.aplicacion.consola.commands.plan.*;
import upm.aplicacion.consola.commands.usuario.ActualizarUsuario;
import upm.aplicacion.consola.commands.usuario.BuscarUsuariosEnPlanesMayoresADuracionYNumActividades;
import upm.aplicacion.consola.commands.usuario.CrearUsuario;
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

        this.servicioUsuario = new ServicioUsuario(this.repositorioUsuario, this.repositorioPlan);
        this.servicioActividad = new ServicioActividad(this.repositorioActividad);
        this.servicioPlan = new ServicioPlan(this.repositorioPlan, this.repositorioUsuario, this.repositorioActividad);

        CommandLineInterface commandLineInterface = new CommandLineInterface(this.repositorioUsuario, this.view);
        commandLineInterface.add(new CrearUsuario(this.servicioUsuario, this.view));
        commandLineInterface.add(new ActualizarUsuario(this.servicioUsuario, this.repositorioUsuario, this.view));
        commandLineInterface.add(new BuscarUsuariosEnPlanesMayoresADuracionYNumActividades(this.servicioUsuario, this.view));

        commandLineInterface.add(new CrearActividad(this.servicioActividad, this.view));
        commandLineInterface.add(new VerTodaActividad(this.servicioActividad, this.view));
        commandLineInterface.add(new CalcularCosteMedioTodasActividades(this.servicioActividad, this.view));
        commandLineInterface.add(new BuscarActividadesMayoresQueAforoYCoste(this.servicioActividad, this.view));

        commandLineInterface.add(new CrearPlan(this.servicioPlan, this.repositorioUsuario, this.view));
        commandLineInterface.add(new UnirsePlan(this.servicioPlan, this.view));
        commandLineInterface.add(new AbandonarPlan(this.servicioPlan, this.view));
        commandLineInterface.add(new ActualizarPlan(this.servicioPlan, this.repositorioUsuario, this.view));
        commandLineInterface.add(new AnadirActividad(this.servicioPlan, this.view));
        commandLineInterface.add(new BorrarPorIdPlan(this.servicioPlan, this.view));
        commandLineInterface.add(new ConsultarCostePlan(this.servicioPlan, this.view));
        commandLineInterface.add(new ConsultarTiempoTotalPlan(this.servicioPlan, this.view));
        commandLineInterface.add(new VerPlanesDisponibles(this.servicioPlan, this.view));
        commandLineInterface.add(new VerPlanesSubscritos(this.servicioPlan, this.view));


        this.errorHandler = new ErrorHandler(commandLineInterface, this.view);

        this.aplicacionSeeder = new AplicacionSeeder(this.repositorioUsuario, this.repositorioActividad, this.repositorioPlan);

        this.aplicacionSeeder.seed();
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

