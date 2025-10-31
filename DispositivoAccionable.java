public abstract class DispositivoAccionable extends Dispositivo implements Accionable {
    protected String accionActual = "inactivo";
    protected String descripcionAccion;
    
    public DispositivoAccionable(String id, String nombre, String fabricante, double consumoElectrico, String descripcionAccion) {
        super(id, nombre, fabricante, consumoElectrico);
        this.descripcionAccion = descripcionAccion;
    }
    
    @Override
    public String getDescripcionAccion() {
        return descripcionAccion;
    }
}