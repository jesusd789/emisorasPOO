package co.edu.udec.poo.jesus.gazabon.domain.model;
import java.util.ArrayList;
import java.util.List;
public class ProgramaResumen extends Programa {
    private final List<Programa> fuentes = new ArrayList<>();
    public ProgramaResumen(String nombre, GeneroPrograma genero, Consorcio consorcio) { super(nombre, genero, consorcio); }
    public void agregarFuente(Programa p) { fuentes.add(p); }
    public List<Programa> getFuentes() { return fuentes; }
}
