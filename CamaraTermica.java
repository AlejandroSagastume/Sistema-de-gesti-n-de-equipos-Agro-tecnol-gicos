import java.util.ArrayList;
import java.util.List;

public class CamaraTermica extends DispositivoMedible implements Registrable {
    private List<String> historico = new ArrayList<>();
    
    public CamaraTermica(String id, String nombre, String fabricante, double consumoElectrico, String resolucion) {
        super(id, nombre, fabricante, consumoElectrico, "Imagen térmica");
        this.ultimaMedicion = "Imagen: " + resolucion;
    }
    
    @Override
    public void guardarRegistro() {
        historico.add("Captura - " + System.currentTimeMillis());
    }
    
    @Override
    public String getUltimoRegistro() {
        return historico.isEmpty() ? "Sin capturas" : historico.get(historico.size() - 1);
    }
    
    @Override
    public String getInfo() {
        guardarRegistro();
        return "CÁMARA TÉRMICA: " + nombre + " | " + ultimaMedicion + " | Consumo: " + consumoElectrico + "W";
    }
    
    @Override
    protected String getDetalles() {
        return "Cámara térmica";
    }
}