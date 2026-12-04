package co.edu.udec.poo.jesus.gazabon.domain.model;
import java.util.ArrayList;
import java.util.List;
public class Programa {
    private final String nombre;
    private final GeneroPrograma genero;
    private final Consorcio consorcio;
    private final List<Conductor> conductores = new ArrayList<>();
    private final List<Operador> operadores = new ArrayList<>();
    private final List<ProduccionPrograma> producciones = new ArrayList<>();
    private final List<Emision> emisiones = new ArrayList<>();
    public Programa(String nombre, GeneroPrograma genero, Consorcio consorcio) { this.nombre = nombre; this.genero = genero; this.consorcio = consorcio; }
    public String getNombre() { return nombre; }
    public GeneroPrograma getGenero() { return genero; }
    public Consorcio getConsorcio() { return consorcio; }
    public void agregarConductor(Conductor c) { conductores.add(c); }
    public void agregarOperador(Operador o) { operadores.add(o); }
    public void agregarProductor(Productor p, TipoProduccion t) { producciones.add(new ProduccionPrograma(p, t)); }
    public boolean cumpleEquipoMinimo() { return !conductores.isEmpty() && !operadores.isEmpty() && !producciones.isEmpty(); }
    public void registrarEmision(Emision e) { emisiones.add(e); }
    public List<Conductor> getConductores() { return conductores; }
    public List<Operador> getOperadores() { return operadores; }
    public List<ProduccionPrograma> getProducciones() { return producciones; }
    public List<Emision> getEmisiones() { return emisiones; }
    @Override public String toString() { return nombre + " (" + genero + ")"; }
}
