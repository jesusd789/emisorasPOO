package co.edu.udec.poo.jesus.gazabon.domain.model;
public class Encuesta {
    private final int totalEncuestados, aprobaciones, rechazos, indiferencias;
    public Encuesta(int total, int aprobaciones, int rechazos, int indiferencias) {
        if (total != aprobaciones + rechazos + indiferencias)
            throw new IllegalArgumentException("Las cifras no cierran: total debe ser aprobaciones + rechazos + indiferencias");
        this.totalEncuestados = total; this.aprobaciones = aprobaciones; this.rechazos = rechazos; this.indiferencias = indiferencias;
    }
    public int getTotalEncuestados() { return totalEncuestados; }
    public int getAprobaciones() { return aprobaciones; }
    public int getRechazos() { return rechazos; }
    public int getIndiferencias() { return indiferencias; }
    public boolean cifrasCierran() { return totalEncuestados == aprobaciones + rechazos + indiferencias; }
    public double porcentajeAprobacion() { return totalEncuestados == 0 ? 0 : 100.0 * aprobaciones / totalEncuestados; }
    public double porcentajeRechazo() { return totalEncuestados == 0 ? 0 : 100.0 * rechazos / totalEncuestados; }
    public double porcentajeIndiferencia() { return totalEncuestados == 0 ? 0 : 100.0 * indiferencias / totalEncuestados; }
}
