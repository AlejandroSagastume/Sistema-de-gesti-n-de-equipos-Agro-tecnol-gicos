public abstract class DispositivoMedible extends Dispositivo implements Medible {
    protected String ultimaMedicion = "sin datos";
    protected String tipoMedicion;
    
    public DispositivoMedible(String id, String nombre, String fabricante, double consumoElectrico, String tipoMedicion) {
        super(id, nombre, fabricante, consumoElectrico);
        this.tipoMedicion = tipoMedicion;
    }
    
    @Override
    public String obtenerMedicion() {
        return ultimaMedicion;
    }
    
    @Override
    public String getTipoMedicion() {
        return tipoMedicion;
    }
}