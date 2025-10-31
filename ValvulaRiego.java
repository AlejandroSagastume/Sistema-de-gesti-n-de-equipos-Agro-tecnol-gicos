import java.util.ArrayList;
import java.util.List;

public class ValvulaRiego extends DispositivoAccionable implements Registrable {
    private List<String> historico = new ArrayList<>();
    private boolean abierta = false;
    
    public ValvulaRiego(String id, String nombre, String fabricante, double consumoElectrico, double diametro, String material, double presion) {
        super(id, nombre, fabricante, consumoElectrico, "Abrir/Cerrar válvula");
    }
    
    @Override
    public boolean ejecutarAccion() {
        abierta = !abierta;
        accionActual = abierta ? "abierto" : "cerrado";
        guardarRegistro();
        return true;
    }
    
    @Override
    public void guardarRegistro() {
        historico.add("Operación: " + accionActual + " - " + System.currentTimeMillis());
    }
    
    @Override
    public String getUltimoRegistro() {
        return historico.isEmpty() ? "Sin operaciones" : historico.get(historico.size() - 1);
    }
    
    @Override
    public String getInfo() {
        return "VÁLVULA RIEGO: " + nombre + " | Estado: " + accionActual + " | Consumo: " + consumoElectrico + "W";
    }
    
    @Override
    protected String getDetalles() {
        return "Válvula";
    }
}