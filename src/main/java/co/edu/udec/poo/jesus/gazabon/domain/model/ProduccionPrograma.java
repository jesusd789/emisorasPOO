package co.edu.udec.poo.jesus.gazabon.domain.model;
public class ProduccionPrograma {
    private final Productor productor;
    private final TipoProduccion tipoProduccion;
    public ProduccionPrograma(Productor productor, TipoProduccion tipo) { this.productor = productor; this.tipoProduccion = tipo; }
    public Productor getProductor() { return productor; }
    public TipoProduccion getTipoProduccion() { return tipoProduccion; }
}
