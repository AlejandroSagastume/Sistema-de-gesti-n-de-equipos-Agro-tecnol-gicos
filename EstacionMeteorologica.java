import java.util.ArrayList;
import java.util.List;

public class EstacionMeteorologica extends DispositivoMedible implements Registrable {
    private List<String> historico = new ArrayList<>();
    
    public EstacionMeteorologica(String id, String nombre, String fabricante, double consumoElectrico) {
        super(id, nombre, fabricante, consumoElectrico, "Meteorología");
        this.ultimaMedicion = "T:25°C H:65%";
    }
    
    @Override
    public void guardarRegistro() {
        historico.add("Registro - " + System.currentTimeMillis());
    }
    
    @Override
    public String getUltimoRegistro() {
        return historico.isEmpty() ? "Sin registros" : historico.get(historico.size() - 1);
    }
    
    @Override
    public String getInfo() {
        guardarRegistro();
        return "ESTACIÓN METEOROLÓGICA: " + nombre + " | " + ultimaMedicion + " | Consumo: " + consumoElectrico + "W";
    }
    
    @Override
    protected String getDetalles() {
        return "Meteorología";
    }
}