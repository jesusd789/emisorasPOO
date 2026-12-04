package co.edu.udec.poo.jesus.gazabon.domain.model;
import java.util.ArrayList;
import java.util.List;
public class Conductor extends Persona {
    private final List<Operador> operadoresPreferidos = new ArrayList<>();
    public Conductor(String cedula, String nombre) { super(cedula, nombre); }
    public void agregarOperadorPreferido(Operador o) { if (!operadoresPreferidos.contains(o)) operadoresPreferidos.add(o); }
    public List<Operador> getOperadoresPreferidos() { return operadoresPreferidos; }
}
