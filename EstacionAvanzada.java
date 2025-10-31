public class EstacionAvanzada extends DispositivoCompleto {
    
    public EstacionAvanzada(String id, String nombre, String fabricante, double consumoElectrico) {
        super(id, nombre, fabricante, consumoElectrico, "Meteorología", "Riego automático");
        this.ultimaMedicion = "T:25°C H:65%";
        this.accionActual = "monitoreo";
    }
    
    @Override
    public boolean ejecutarAccion() {
        accionActual = "regando";
        guardarRegistro();
        return true;
    }
    
    @Override
    public String getInfo() {
        guardarRegistro();
        return "ESTACIÓN AVANZADA: " + nombre + " | [MEDIBLE+ACCIONABLE+REGISTRABLE] | Consumo: " + consumoElectrico + "W";
    }
    
    @Override
    protected String getDetalles() {
        return "Estación completa";
    }
}