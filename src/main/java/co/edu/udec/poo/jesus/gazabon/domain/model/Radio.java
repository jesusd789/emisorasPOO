package co.edu.udec.poo.jesus.gazabon.domain.model;
import java.util.ArrayList;
import java.util.List;
public class Radio {
    private final String nombre;
    private final double frecuencia;
    private final TipoTransmision tipo;
    private final List<Emision> emisiones = new ArrayList<>();
    public Radio(String nombre, double frecuencia, TipoTransmision tipo) { this.nombre = nombre; this.frecuencia = frecuencia; this.tipo = tipo; }
    public String getNombre() { return nombre; }
    public double getFrecuencia() { return frecuencia; }
    public TipoTransmision getTipo() { return tipo; }
    public void registrarEmision(Emision e) { emisiones.add(e); }
    public List<Emision> getEmisiones() { return emisiones; }
    @Override public String toString() { return nombre + " " + frecuencia + " " + tipo; }
}
