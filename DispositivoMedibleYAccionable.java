public abstract class DispositivoMedibleYAccionable extends Dispositivo implements Medible, Accionable {
    protected String ultimaMedicion = "sin datos";
    protected String tipoMedicion;
    protected String accionActual = "inactivo";
    protected String descripcionAccion;
    
    public DispositivoMedibleYAccionable(String id, String nombre, String fabricante, double consumoElectrico, String tipoMedicion, String descripcionAccion) {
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
}