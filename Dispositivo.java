import java.util.Objects;

public abstract class Dispositivo implements Comparable<Dispositivo> {
    protected String id, nombre, fabricante, estado;
    protected double consumoElectrico;
    
    public Dispositivo(String id, String nombre, String fabricante, double consumoElectrico) {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumoElectrico = consumoElectrico;
        this.estado = "activo";
    }
    
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getFabricante() { return fabricante; }
    public double getConsumoElectrico() { return consumoElectrico; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    public abstract String getInfo();
    protected abstract String getDetalles();
    
    @Override
    public String toString() {
        return String.format("[%s] %s | %.2f W", id, nombre, consumoElectrico);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Dispositivo that = (Dispositivo) o;
        return Objects.equals(id, that.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public int compareTo(Dispositivo otro) {
        return Double.compare(this.consumoElectrico, otro.consumoElectrico);
    }
}