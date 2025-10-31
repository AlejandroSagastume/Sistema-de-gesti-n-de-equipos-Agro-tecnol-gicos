import java.util.ArrayList;
import java.util.List;

public class SistemaRiego extends DispositivoAccionable implements Registrable {
    private List<String> historico = new ArrayList<>();
    private String tipoRiego;
    
    public SistemaRiego(String id, String nombre, String fabricante, double consumoElectrico, String tipoRiego, double area, double presion) {
        super(id, nombre, fabricante, consumoElectrico, "Riego " + tipoRiego);
        this.tipoRiego = tipoRiego;
    }
    
    @Override
    public boolean ejecutarAccion() {
        accionActual = "regando";
        guardarRegistro();
        return true;
    }
    
    @Override
    public void guardarRegistro() {
        historico.add("Riego - " + System.currentTimeMillis());
    }
    
    @Override
    public String getUltimoRegistro() {
        return historico.isEmpty() ? "Sin ciclos" : historico.get(historico.size() - 1);
    }
    
    @Override
    public String getInfo() {
        return "SISTEMA RIEGO: " + nombre + " | Tipo: " + tipoRiego + " | Consumo: " + consumoElectrico + "W";
    }
    
    @Override
    protected String getDetalles() {
        return "Sistema " + tipoRiego;
    }
}