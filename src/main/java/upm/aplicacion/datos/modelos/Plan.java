package upm.aplicacion.datos.modelos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Plan {
    private static final int AFORO_MIN = 0;
    private static final int DESCANSO_POR_ACTIVIDAD = 20;
    private final List<Actividad> actividades;
    private final List<Usuario> participantes;
    private Usuario dueno;
    private String nombre;
    private LocalDateTime fechaHora;
    private String lugar;
    private Integer aforo;
    private Integer id;

    public Plan(Usuario usuario, String nombre, LocalDateTime fechaHora, String lugar) {
        this(usuario, nombre, fechaHora, lugar, null);
    }

    public Plan(Usuario usuario, String nombre, LocalDateTime fechaHora, String lugar, Integer aforo) {
        this.nombre = nombre;
        this.fechaHora = fechaHora;
        this.lugar = lugar;
        this.aforo = this.comprobarAforoValido(aforo);
        this.dueno = usuario;
        this.actividades = new ArrayList<>();
        this.participantes = new ArrayList<>();
        this.id = null;
    }

    private Integer comprobarAforoValido(Integer aforo) {
        if (aforo != null && aforo < AFORO_MIN) {
            throw new RuntimeException("El aforo es no puede ser negativo" + aforo);
        }
        return aforo;
    }

    public void anadirActividad(Actividad actividad) {
        if(this.aforo == null){
            this.aforo = actividad.getAforo();
        }
        else {
            if (actividad.getAforo()!= null && this.participantes.size() > actividad.getAforo()) {
                throw new RuntimeException("El Nº de participantes actuales es mayor al aforo de la actividad" + actividad);
            }
            if (this.actividades.contains(actividad)) {
                throw new RuntimeException("La actividad ya se había añadido anteriormente" + actividad);
            }
            this.actividades.add(actividad);
            if (actividad.getAforo()!= null && actividad.getAforo() < this.aforo) {
                this.aforo = actividad.getAforo();
            }
        }
    }

    public void unirseParticipante(Usuario usuario) {
        if (this.participantes.size() == this.aforo) {
            throw new RuntimeException("No te puedes unir, el aforo de participantes está completo" + usuario);
        }
        if (this.participantes.contains(usuario)) {
            throw new RuntimeException("El usuario ya se había unido anteriormente" + usuario);
        }
        this.participantes.add(usuario);
    }

    public void abandonarParticipante(Usuario usuario) {
        this.participantes.remove(usuario);
    }

    public int calcularTiempoTotalEnMinutos() {
        int total = 0;
        for (Actividad actividad : this.actividades) {
            total += actividad.getDuracion() + DESCANSO_POR_ACTIVIDAD;
        }
        return total;
    }

    public float calcularCosteTotal(int edad) {
        float total = 0;
        for (Actividad actividad : this.actividades) {
            total += actividad.comprobarPrecioConDescuento(edad);
        }
        return total;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDateTime getFechaHora() {
        return this.fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        if(fechaHora.isBefore(LocalDateTime.now())){
            throw new RuntimeException("No se puede poner una fecha anterior al momento actual");
        }
        this.fechaHora = fechaHora;
    }

    public String getLugar() {
        return this.lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public Integer getAforo() {
        return this.aforo;
    }

    public void setAforo(Integer aforo) {
        this.aforo = aforo;
    }

    public Usuario getDueno() {
        return this.dueno;
    }

    public void setDueno(Usuario dueno) {
        this.dueno = dueno;
    }

    public List<Usuario> getParticipantes() {
        return this.participantes;
    }

    public List<Actividad> getActividades() {
        return this.actividades;
    }

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String toString() {
        return "Plan{" +
                "actividades=" + actividades +
                ", participantes=" + participantes +
                ", dueno=" + dueno +
                ", nombre='" + nombre + '\'' +
                ", fechaHora=" + fechaHora +
                ", lugar='" + lugar + '\'' +
                ", aforo=" + aforo +
                ", id=" + id +
                '}';
    }
}
