import java.util.ArrayList;
import java.util.List;

public class DronAspersor extends Dispositivo implements Medible, Accionable, Registrable {
    private List<String> historico = new ArrayList<>();
    private double capacidad;
    private String medicion = "Humedad: 65%";
    
    public DronAspersor(String id, String nombre, String fabricante, double consumoElectrico, double capacidad, double caudal) {
        super(id, nombre, fabricante, consumoElectrico);
        this.capacidad = capacidad;
    }
    
    @Override
    public String obtenerMedicion() {
        return medicion;
    }
    
    @Override
    public String getTipoMedicion() {
        return "Humedad del suelo";
    }
    
    @Override
    public boolean ejecutarAccion() {
        guardarRegistro();
        return true;
    }
    
    @Override
    public String getDescripcionAccion() {
        return "Riego por aspersión";
    }
    
    @Override
    public void guardarRegistro() {
        historico.add("Aspersión - " + System.currentTimeMillis());
    }
    
    @Override
    public String getUltimoRegistro() {
        return historico.isEmpty() ? "Sin operaciones" : historico.get(historico.size() - 1);
    }
    
    @Override
    public String getInfo() {
        return "DRON ASPERSOR: " + nombre + " | [MEDIBLE+ACCIONABLE+REGISTRABLE] | Consumo: " + consumoElectrico + "W";
    }
    
    @Override
    protected String getDetalles() {
        return "Dron híbrido";
    }
}