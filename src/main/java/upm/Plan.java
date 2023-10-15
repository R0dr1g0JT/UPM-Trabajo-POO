package upm;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Plan {
    private static final int PARTICIPANTES_MIN = 0;
    private static final int DESCANSO_POR_ACTIVIDAD = 20;
    private final List<Actividad> actividades;
    private final List<Usuario> participantes;
    private final String nombreDueno;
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
        this.nombreDueno = usuario.getNombre();
        this.actividades = new ArrayList<>();
        this.participantes = new ArrayList<>();
    }

    private Integer comprobarNumNegativo(Integer aforo) {
        if (aforo < PARTICIPANTES_MIN) {
            aforo = -aforo;
        }
        return aforo;
    }

    public void anadirActividad(Actividad actividad, Usuario usuario) {
        if (this.nombreDueno.equalsIgnoreCase(usuario.getNombre())) {
            this.actividades.add(actividad);
            if (actividad.getAforo() < this.aforo) {
                this.aforo = actividad.getAforo();
            }
        }
    }

    public void unirseComoParticipante(Usuario participante) {
        if (this.participantes.size() < this.aforo && !this.participantes.contains(participante) && participante.isLogin()) {
            this.participantes.add(participante);
        }
    }

    public void abandonarComoParticipante(Usuario participante) {
        if (participante.isLogin()) {
            this.participantes.remove(participante);
        }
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
        if (this.participantes.contains(usuario) && usuario.isLogin()) {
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

    public String getNombreDueno() {
        return this.nombreDueno;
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
                ", nombreDueno='" + nombreDueno + '\'' +
                ", nombre='" + nombre + '\'' +
                ", fecha=" + fecha +
                ", hora=" + hora +
                ", lugar='" + lugar + '\'' +
                ", aforo=" + aforo +
                '}';
    }
}
