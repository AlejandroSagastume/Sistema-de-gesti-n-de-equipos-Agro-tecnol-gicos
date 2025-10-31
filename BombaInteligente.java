import java.util.ArrayList;
import java.util.List;

public class BombaInteligente extends DispositivoAccionable implements Registrable {
    private List<String> historico = new ArrayList<>();
    
    public BombaInteligente(String id, String nombre, String fabricante, double consumoElectrico, double capacidad, double presion) {
        super(id, nombre, fabricante, consumoElectrico, "Bombeo de agua");
    }
    
    @Override
    public boolean ejecutarAccion() {
        accionActual = "bombeando";
        guardarRegistro();
        return true;
    }
    
    @Override
    public void guardarRegistro() {
        historico.add("Bombeo - " + System.currentTimeMillis());
    }
    
    @Override
    public String getUltimoRegistro() {
        return historico.isEmpty() ? "Sin operaciones" : historico.get(historico.size() - 1);
    }
    
    @Override
    public String getInfo() {
        return "BOMBA INTELIGENTE: " + nombre + " | Estado: " + accionActual + " | Consumo: " + consumoElectrico + "W";
    }
    
    @Override
    protected String getDetalles() {
        return "Bomba";
    }
}