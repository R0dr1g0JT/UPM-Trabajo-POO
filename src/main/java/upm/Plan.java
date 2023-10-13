package upm;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Plan {
    private String nombre;
    private LocalDate fecha;
    private LocalDateTime hora;
    private String lugar;
    private Integer participantesMax;
    private List<Actividad> actividades;
    private List<Usuario> participantes;
    private static final Integer PARTICIPANTES_MIN = 0;

    public Plan(String nombre, LocalDate fecha, LocalDateTime hora, String lugar) {
        this(nombre, fecha, hora, lugar, Integer.MAX_VALUE);
    }

    public Plan(String nombre, LocalDate fecha, LocalDateTime hora, String lugar, Integer participantesMax) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.hora = hora;
        this.lugar = lugar;
        this.participantesMax = comprobarNumNegativo(participantesMax);
    }

    private Integer comprobarNumNegativo(Integer participantesMax) {
        if (participantesMax < PARTICIPANTES_MIN) {
            participantesMax = -participantesMax;
        }
        return participantesMax;
    }



    public String getNombre() {
        return nombre;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalDateTime getHora() {
        return hora;
    }

    public String getLugar() {
        return lugar;
    }

    public Integer getParticipantesMax() {
        return participantesMax;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setHora(LocalDateTime hora) {
        this.hora = hora;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public void setParticipantesMax(Integer participantesMax) {
        this.participantesMax = comprobarNumNegativo(participantesMax);
    }

    public String toString() {
        return "Plan{" +
                "nombre='" + nombre + '\'' +
                ", fecha=" + fecha +
                ", hora=" + hora +
                ", lugar='" + lugar + '\'' +
                ", participantesMax=" + participantesMax +
                '}';
    }
}
