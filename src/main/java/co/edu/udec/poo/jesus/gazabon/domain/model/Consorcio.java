package co.edu.udec.poo.jesus.gazabon.domain.model;
public class Consorcio {
    private final Radio radio;
    private final CompaniaProductora productora;
    public Consorcio(Radio radio, CompaniaProductora productora) {
        if (radio == null || productora == null) throw new IllegalArgumentException("Un consorcio requiere 1 radio y 1 productora");
        this.radio = radio; this.productora = productora;
    }
    public Radio getRadio() { return radio; }
    public CompaniaProductora getProductora() { return productora; }
    @Override public String toString() { return radio.getNombre() + " + " + productora.getNombre(); }
}
