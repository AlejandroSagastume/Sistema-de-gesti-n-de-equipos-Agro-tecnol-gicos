public class SensorGenerico extends DispositivoMedible {
    private String tipoGenerico;
    
    public SensorGenerico(String id, String nombre, String fabricante, double consumoElectrico, String tipoGenerico) {
        super(id, nombre, fabricante, consumoElectrico, "Medición genérica");
        this.tipoGenerico = tipoGenerico;
        this.ultimaMedicion = "75.5 unidades";
    }
    
    @Override
    public String getInfo() {
        return "SENSOR GENÉRICO: " + nombre + " | Tipo: " + tipoGenerico + " | Consumo: " + consumoElectrico + "W";
    }
    
    @Override
    protected String getDetalles() { 
        return "Sensor genérico: " + tipoGenerico; 
    }
}