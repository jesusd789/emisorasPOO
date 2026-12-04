package co.edu.udec.poo.jesus.gazabon.domain.model;
import java.time.LocalDate;
import java.time.LocalTime;
public class Emision {
    private final LocalDate fecha;
    private final LocalTime horaInicio;
    private final int duracionMinutos;
    private final boolean esRepeticion;
    private final Radio radio;
    private final Programa programa;
    private Encuesta encuesta;
    public Emision(LocalDate fecha, LocalTime horaInicio, int duracionMinutos, boolean esRepeticion, Radio radio, Programa programa) {
        this.fecha = fecha; this.horaInicio = horaInicio; this.duracionMinutos = duracionMinutos;
        this.esRepeticion = esRepeticion; this.radio = radio; this.programa = programa;
        radio.registrarEmision(this); programa.registrarEmision(this);
    }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public int getDuracionMinutos() { return duracionMinutos; }
    public boolean isEsRepeticion() { return esRepeticion; }
    public Radio getRadio() { return radio; }
    public Programa getPrograma() { return programa; }
    public Encuesta getEncuesta() { return encuesta; }
    public void registrarEncuesta(Encuesta e) { this.encuesta = e; }
    @Override public String toString() { return programa.getNombre() + " en " + radio.getNombre() + " " + fecha + " " + horaInicio + " (" + duracionMinutos + " min)" + (esRepeticion ? " [repeticion]" : ""); }
}
