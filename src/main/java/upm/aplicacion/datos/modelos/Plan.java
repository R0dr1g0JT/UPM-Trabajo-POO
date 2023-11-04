package upm.aplicacion.datos.modelos;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Plan {
    private static final int PARTICIPANTES_MIN = 0;
    private static final int DESCANSO_POR_ACTIVIDAD = 20;
    private final List<Actividad> actividades;
    private final List<Usuario> participantes;
    private Usuario dueno;
    private String nombre;
    private LocalDate fecha;
    private LocalDateTime hora;
    private String lugar;
    private Integer aforo;

    public Plan(Usuario usuario, String nombre, LocalDate fecha, LocalDateTime hora, String lugar) {
        this(usuario, nombre, fecha, hora, lugar, Integer.MAX_VALUE);
    }

    public Plan(Usuario usuario, String nombre, LocalDate fecha, LocalDateTime hora, String lugar, Integer aforo) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.hora = hora;
        this.lugar = lugar;
        this.aforo = this.comprobarNumNegativo(aforo);
        this.dueno = usuario;
        this.actividades = new ArrayList<>();
        this.participantes = new ArrayList<>();
    }

    private Integer comprobarNumNegativo(Integer aforo) {
        if (aforo < PARTICIPANTES_MIN) {
            aforo = -aforo;
        }
        return aforo;
    }

    public void anadirActividad(Actividad actividad) {
        if(this.participantes.size() > actividad.getAforo()){
            throw new RuntimeException("El Nº de participantes actuales es mayor al aforo de la actividad" + actividad);
        }
        if(this.actividades.contains(actividad)){
            throw new RuntimeException("La actividad ya se había añadido anteriormente" + actividad);
        }
        this.actividades.add(actividad);
        if (actividad.getAforo() < this.aforo) {
            this.aforo = actividad.getAforo();
        }
    }

    public void unirseParticipante(Usuario usuario){
        if(this.participantes.size() < this.aforo){
            throw new RuntimeException("No te puedes unir, el aforo de participantes está completo" + usuario);
        }
        if(this.participantes.contains(usuario)){
            throw new RuntimeException("El usuario ya se había unido anteriormente" + usuario);
        }
        this.participantes.add(usuario);
    }

    public void abandonarParticipante(Usuario usuario){
        this.participantes.remove(usuario);
    }

    public int calcularTiempoTotal() {
        int total = 0;
        for (int contador = 0; contador < this.actividades.size(); contador++) {
            total += this.actividades.get(contador).getDuracion() + DESCANSO_POR_ACTIVIDAD;
        }
        return total;
    }

    public float calcularCosteTotal(Usuario usuario) {
        float total = 0;
        if (this.participantes.contains(usuario) ){
            for (int contador = 0; contador < this.actividades.size(); contador++) {
                total += this.actividades.get(contador).comprobarPrecioConDescuento(usuario.getEdad());
            }
        }
        return total;
    }

    public String getNombre() {
        return this.nombre;
    }

    public LocalDate getFecha() {
        return this.fecha;
    }

    public LocalDateTime getHora() {
        return this.hora;
    }

    public String getLugar() {
        return this.lugar;
    }

    public Integer getAforo() {
        return this.aforo;
    }

    public Usuario getDueno() {
        return this.dueno;
    }

    public List<Usuario> getParticipantes() {
        return this.participantes;
    }

    public List<Actividad> getActividades() {
        return this.actividades;
    }

    public String toString() {
        return "Plan{" +
                "actividades=" + actividades +
                ", participantes=" + participantes +
                ", nombreDueno='" + dueno + '\'' +
                ", nombre='" + nombre + '\'' +
                ", fecha=" + fecha +
                ", hora=" + hora +
                ", lugar='" + lugar + '\'' +
                ", aforo=" + aforo +
                '}';
    }
}
