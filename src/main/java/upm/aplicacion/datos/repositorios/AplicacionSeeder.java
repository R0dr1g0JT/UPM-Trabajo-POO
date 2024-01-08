package upm.aplicacion.datos.repositorios;

import upm.aplicacion.datos.modelos.*;
import upm.aplicacion.datos.repositorios.repositorios_mapa.RepositorioActividadMapa;
import upm.aplicacion.datos.repositorios.repositorios_mapa.RepositorioPlanMapa;
import upm.aplicacion.datos.repositorios.repositorios_mapa.RepositorioUsuarioMapa;

import java.time.LocalDateTime;

public class AplicacionSeeder {
    private final RepositorioUsuario repositorioUsuario;
    private final RepositorioPlan repositorioPlan;
    private final RepositorioActividad repositorioActividad;

    public AplicacionSeeder() {
        this(new RepositorioUsuarioMapa(), new RepositorioActividadMapa(), new RepositorioPlanMapa());
    }

    public AplicacionSeeder(RepositorioUsuario repositorioUsuario, RepositorioActividad repositorioActividad, RepositorioPlan repositorioPlan) {
        this.repositorioUsuario = repositorioUsuario;
        this.repositorioPlan = repositorioPlan;
        this.repositorioActividad = repositorioActividad;
    }

    public void seed() {
        Usuario[] usuarios = {
                Usuario.builder().nombre("Manolo").edad(15).movil(111111111).contrasena("manolo").build(),
                Usuario.builder().nombre("Juan").edad(80).movil(222222222).contrasena("juan").build(),
                Usuario.builder().nombre("María").edad(24).movil(333333333).contrasena("maría").build(),
                Usuario.builder().nombre("Sofía").edad(30).movil(444444444).contrasena("sofia").build(),
                Usuario.builder().nombre("Pepe").edad(67).movil(555555555).contrasena("pepe").build()
        };
        for (Usuario usuario : usuarios) {
            this.repositorioUsuario.crear(usuario);
        }

        Actividad[] actividades = {
                new Cine("Avengers", "La peli End Game", 180, 12.5f),
                new Cine("FNAF the film", "Oh, it's the Freddy Fazbear film", 120, 15f, 5),
                new Teatro("Peppa Pig", "Recomendado para niños < 10", 60, 30f),
                new Teatro("Blancanieves", "Es blanca como la nieve", 30, 40.25f, 3),
                new Generica("Ir en canoa", "Alquilar unas canoas", 10, 5.5f),
                new Generica("Noche de bicicletas", "Se alquilan en Malaga", 30, 0f, 5)
        };
        for (Actividad actividad : actividades) {
            this.repositorioActividad.crear(actividad);
        }

        Plan[] planes = {
                new Plan(usuarios[0], "Todo Cine", LocalDateTime.now().plusDays(2), "Nassica (Getafe)", null),
                new Plan(usuarios[0], "Todo Teatro", LocalDateTime.now(), "Madrid", null),
                new Plan(usuarios[0], "Cine y Teatro", LocalDateTime.now().minusMinutes(30), "XMadrid", null),
                new Plan(usuarios[0], "Cine y Generica", LocalDateTime.now().plusMinutes(300), "Parla", null),
                new Plan(usuarios[0], "Teatro y Generica", LocalDateTime.now().plusMinutes(15), "Vallecas", null)
        };
        planes[0].anadirActividad(actividades[0]);
        planes[0].anadirActividad(actividades[1]);

        planes[1].anadirActividad(actividades[2]);
        planes[1].anadirActividad(actividades[3]);

        planes[2].anadirActividad(actividades[0]);
        planes[2].anadirActividad(actividades[2]);
        planes[2].anadirActividad(actividades[1]);
        planes[2].anadirActividad(actividades[3]);

        planes[3].anadirActividad(actividades[0]);
        planes[3].anadirActividad(actividades[4]);
        planes[3].anadirActividad(actividades[1]);

        planes[4].anadirActividad(actividades[4]);
        planes[4].anadirActividad(actividades[2]);
        planes[4].anadirActividad(actividades[3]);

        planes[1].unirseParticipante(usuarios[0]);
        planes[3].unirseParticipante(usuarios[0]);

        for (Plan plan : planes) {
            this.repositorioPlan.crear(plan);
        }

    }

    public RepositorioUsuario getRepositorioUsuario() {
        return repositorioUsuario;
    }

    public RepositorioPlan getRepositorioPlan() {
        return repositorioPlan;
    }

    public RepositorioActividad getRepositorioActividad() {
        return repositorioActividad;
    }
}
