package co.edu.udec.poo.jesus.gazabon.domain.model;
import java.util.ArrayList;
import java.util.List;
public class SistemaEncuestas {
    private final List<Radio> radios = new ArrayList<>();
    private final List<Programa> programas = new ArrayList<>();
    private final List<CompaniaProductora> companias = new ArrayList<>();
    private final List<Persona> personas = new ArrayList<>();
    public void registrarRadio(Radio r) { if (buscarRadio(r.getNombre()) != null) throw new IllegalArgumentException("Radio ya existe"); radios.add(r); }
    public void registrarPrograma(Programa p) { if (buscarPrograma(p.getNombre()) != null) throw new IllegalArgumentException("Programa ya existe"); programas.add(p); }
    public void registrarCompania(CompaniaProductora c) {
        for (CompaniaProductora x : companias)
            if (x.getNombre().equalsIgnoreCase(c.getNombre()) || x.getRfc().equals(c.getRfc()))
                throw new IllegalArgumentException("Ya existe una productora con ese nombre o RFC");
        companias.add(c);
    }
    public void registrarPersona(Persona p) { if (buscarPersona(p.getCedula()) != null) throw new IllegalArgumentException("Cedula ya registrada"); personas.add(p); }
    public Radio buscarRadio(String n) { for (Radio r : radios) if (r.getNombre().equalsIgnoreCase(n)) return r; return null; }
    public Programa buscarPrograma(String n) { for (Programa p : programas) if (p.getNombre().equalsIgnoreCase(n)) return p; return null; }
    public CompaniaProductora buscarCompania(String rfc) { for (CompaniaProductora c : companias) if (c.getRfc().equals(rfc)) return c; return null; }
    public Persona buscarPersona(String ced) { for (Persona p : personas) if (p.getCedula().equals(ced)) return p; return null; }
    public List<Radio> listarRadios() { return radios; }
    public List<Programa> listarProgramas() { return programas; }
    public List<CompaniaProductora> listarCompanias() { return companias; }
    public List<Persona> listarPersonas() { return personas; }
}
