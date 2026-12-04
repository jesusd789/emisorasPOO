package co.edu.udec.poo.jesus.gazabon.domain.model;
public abstract class Persona {
    private final String cedula;
    private final String nombre;
    private CompaniaProductora compania;
    protected Persona(String cedula, String nombre) { this.cedula = cedula; this.nombre = nombre; }
    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public CompaniaProductora getCompania() { return compania; }
    void setCompania(CompaniaProductora c) { this.compania = c; }
    @Override public String toString() { return getClass().getSimpleName() + " " + nombre + " (" + cedula + ")"; }
}
