import java.util.ArrayList;
import java.util.List;

public class DronMonitoreo extends DispositivoMedible implements Registrable {
    private List<String> historico = new ArrayList<>();
    private double altitud;
    
    public DronMonitoreo(String id, String nombre, String fabricante, double consumoElectrico, String resolucion, double altitud, double bateria) {
        super(id, nombre, fabricante, consumoElectrico, "Multiespectral");
        this.altitud = altitud;
        this.ultimaMedicion = "Imagen " + resolucion + "MP";
    }
    
    @Override
    public void guardarRegistro() {
        historico.add("Vuelo - " + System.currentTimeMillis());
    }
    
    @Override
    public String getUltimoRegistro() {
        return historico.isEmpty() ? "Sin vuelos" : historico.get(historico.size() - 1);
    }
    
    @Override
    public String getInfo() {
        guardarRegistro();
        return "DRON MONITOREO: " + nombre + " | Altitud: " + altitud + "m | Consumo: " + consumoElectrico + "W";
    }
    
    @Override
    protected String getDetalles() {
        return "Dron multiespectral";
    }
}