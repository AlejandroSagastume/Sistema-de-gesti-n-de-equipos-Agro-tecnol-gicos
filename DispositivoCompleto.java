import java.util.ArrayList;
import java.util.List;

public abstract class DispositivoCompleto extends Dispositivo implements Medible, Accionable, Registrable {
    protected String ultimaMedicion = "sin datos";
    protected String tipoMedicion;
    protected String accionActual = "inactivo";
    protected String descripcionAccion;
    protected List<String> historico = new ArrayList<>();
    
    public DispositivoCompleto(String id, String nombre, String fabricante, double consumoElectrico, String tipoMedicion, String descripcionAccion) {
        super(id, nombre, fabricante, consumoElectrico);
        this.tipoMedicion = tipoMedicion;
        this.descripcionAccion = descripcionAccion;
    }
    
    @Override
    public String obtenerMedicion() {
        return ultimaMedicion;
    }
    
    @Override
    public String getTipoMedicion() {
        return tipoMedicion;
    }
    
    @Override
    public String getDescripcionAccion() {
        return descripcionAccion;
    }
    
    @Override
    public void guardarRegistro() {
        historico.add(accionActual + " - " + System.currentTimeMillis());
    }
    
    @Override
    public String getUltimoRegistro() {
        return historico.isEmpty() ? "Sin registros" : historico.get(historico.size() - 1);
    }
}