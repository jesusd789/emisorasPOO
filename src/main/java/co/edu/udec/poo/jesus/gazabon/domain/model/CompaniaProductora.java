package co.edu.udec.poo.jesus.gazabon.domain.model;
import java.util.ArrayList;
import java.util.List;
public class CompaniaProductora {
    private final String rfc;
    private final String nombre;
    private final List<String> telefonos = new ArrayList<>();
    private final List<Persona> personal = new ArrayList<>();
    public CompaniaProductora(String rfc, String nombre) { this.rfc = rfc; this.nombre = nombre; }
    public void agregarTelefono(String t) { telefonos.add(t); }
    public void agregarPersona(Persona p) {
        if (p.getCompania() != null && p.getCompania() != this)
            throw new IllegalArgumentException("La persona ya trabaja en " + p.getCompania().getNombre());
        if (!personal.contains(p)) { personal.add(p); p.setCompania(this); }
    }
    public List<Persona> getPersonal() { return personal; }
    public List<String> getTelefonos() { return telefonos; }
    public String getRfc() { return rfc; }
    public String getNombre() { return nombre; }
    @Override public String toString() { return nombre + " [RFC " + rfc + "]"; }
}
