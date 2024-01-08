package upm.aplicacion.datos.modelos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Plan {
    private static final int AFORO_MIN = 0;
    private static final int DESCANSO_POR_ACTIVIDAD = 20;
    private final Usuario dueno;
    private final String nombre;
    private final LocalDateTime fechaHora;
    private final String lugar;
    private List<Actividad> actividades;
    private List<Usuario> participantes;
    private Integer aforo;
    private Integer id;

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
            throw new InvalidAttributeException("El aforo no puede ser negativo");
        }
        return aforo;
    }

    public void anadirActividad(Actividad actividad) {
        if (this.aforo == null) {
            if (this.actividades.contains(actividad)) {
                throw new RuntimeException("La actividad ya se había añadido anteriormente");
            }
            this.aforo = actividad.getAforo();
            this.actividades.add(actividad);
        } else {
            if (actividad.getAforo() == null || actividad.getAforo() > this.aforo) {
                throw new InvalidAttributeException("No se puede añadir una actividad con mayor aforo que el del plan. " +
                        "AforoActividad = " + actividad.getAforo() + ", AforoPlan = " + this.aforo);
            }
            if (this.participantes.size() > actividad.getAforo()) {
                throw new InvalidAttributeException("El Nº de participantes actuales es mayor al aforo de la actividad. " +
                        "NumParticipantes = " + this.participantes.size() + "AforoActividad = " + actividad.getAforo());
            }
            if (this.actividades.contains(actividad)) {
                throw new RuntimeException("La actividad ya se había añadido anteriormente");
            }
            this.actividades.add(actividad);
            this.aforo = actividad.getAforo();
        }
    }

    public void eliminarActividad(Actividad actividad) {
        this.actividades.remove(actividad);
    }

    public void unirseParticipante(Usuario usuario) {
        if (this.aforo == null) {
            this.participantes.add(usuario);
        } else {
            if (this.participantes.size() == this.aforo) {
                throw new RuntimeException("No te puedes unir, el aforo de participantes está completo");
            }
            if (this.participantes.contains(usuario)) {
                throw new RuntimeException("El usuario ya se había unido anteriormente");
            }
            this.participantes.add(usuario);
        }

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
            total += actividad.calcularPrecioConDescuento(edad);
        }
        return total;
    }

    public String getNombre() {
        return this.nombre;
    }

    public LocalDateTime getFechaHora() {
        return this.fechaHora;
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

    public void setParticipantes(List<Usuario> participantes) {
        if (participantes.size() > this.aforo) {
            throw new InvalidAttributeException("El numero de participantes es mas grande que el aforo. " +
                    "Aforo = " + this.aforo + " " + "Participantes = " + participantes.size());
        }
        this.participantes = participantes;
    }

    public List<Actividad> getActividades() {
        return this.actividades;
    }

    public void setActividades(List<Actividad> actividades) {
        this.actividades = actividades;
    }

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    private List<String> getNombreDeActividades() {
        List<String> nombresActividades = new ArrayList<>();
        for (Actividad actividad : this.actividades) {
            nombresActividades.add(actividad.getNombre());
        }
        return nombresActividades;
    }

    private List<String> getNombreDeParticipantes() {
        List<String> nombresParticipantes = new ArrayList<>();
        for (Usuario participante : this.participantes) {
            nombresParticipantes.add(participante.getNombre());
        }
        return nombresParticipantes;
    }

    public String toString() {
        return "Plan{" +
                "dueno=" + dueno.getNombre() +
                ", nombre='" + nombre + '\'' +
                ", fechaHora=" + fechaHora +
                ", lugar='" + lugar + '\'' +
                ", aforo=" + aforo +
                ", id=" + id +
                ", actividades=" + this.getNombreDeActividades() +
                ", participantes=" + this.getNombreDeParticipantes() +
                '}';
    }
}
