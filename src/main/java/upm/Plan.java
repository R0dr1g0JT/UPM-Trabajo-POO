package upm;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Plan {
    private String nombre;
    private LocalDate fecha;
    private LocalDateTime hora;
    private String lugar;
    private Integer aforo;
    private List<Actividad> actividades;
    private List<Usuario> participantes;
    private Usuario dueno;
    private static final int PARTICIPANTES_MIN = 0;
    private static final int DESCANSO_POR_ACTIVIDAD = 20;

    public Plan(Usuario usuario, String nombre, LocalDate fecha, LocalDateTime hora, String lugar) {
        this(usuario, nombre, fecha, hora, lugar, Integer.MAX_VALUE);
    }

    public Plan(Usuario usuario, String nombre, LocalDate fecha, LocalDateTime hora, String lugar, Integer aforo) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.hora = hora;
        this.lugar = lugar;
        this.aforo = comprobarNumNegativo(aforo);
        this.dueno = usuario;
    }

    private Integer comprobarNumNegativo(Integer participantesMax) {
        if (participantesMax < PARTICIPANTES_MIN) {
            aforo = -participantesMax;
        }
        return participantesMax;
    }

    public void anadirActividad(Actividad actividad, Usuario usuario) {
        if (actividad.getAforo() < this.aforo && this.dueno.getNombre().equalsIgnoreCase(usuario.getNombre())) {
            this.actividades.add(actividad);
            this.aforo = actividad.getAforo();
        }
    }

    public void unirseComoParticipante(Usuario participante) {
        boolean repetido = false;
        if (participantes.size() < this.aforo) {
            for (int contador = 0; contador < participantes.size() && !repetido; contador++) {
                if (participantes.get(contador).getNombre().equalsIgnoreCase(participante.getNombre())) {
                    repetido = true;
                }
            }
            if (!repetido) {
                this.participantes.add(participante);
                this.aforo++;
            }
        }
    }

    public int calcularTiempoTotal() {
        int total = 0;
        for (int contador = 0; contador < actividades.size(); contador++) {
            total += actividades.get(contador).getDuracion() + DESCANSO_POR_ACTIVIDAD;
        }
        return total;
    }

    public float calcularCosteTotal(Usuario usuario) {
        float total = 0;
        for (int contador = 0; contador < actividades.size(); contador++) {
            total = actividades.get(contador).realizarPrecioConDescuento(usuario.getEdad());
        }
        return total;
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
        return aforo;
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
        this.aforo = comprobarNumNegativo(participantesMax);
    }

    public String toString() {
        return "Plan{" +
                "nombre='" + nombre + '\'' +
                ", fecha=" + fecha +
                ", hora=" + hora +
                ", lugar='" + lugar + '\'' +
                ", participantesMax=" + aforo +
                '}';
    }
}
