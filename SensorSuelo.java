public class SensorSuelo extends DispositivoMedible {
    private String tipoSensor;
    private double profundidad;
    
    public SensorSuelo(String id, String nombre, String fabricante, double consumoElectrico, String tipoSensor, double profundidad) {
        super(id, nombre, fabricante, consumoElectrico, "Medición de suelo");
        this.tipoSensor = tipoSensor;
        this.profundidad = profundidad;
        this.ultimaMedicion = tipoSensor + ": 65.5%";
    }
    
    @Override
    public String getInfo() {
        return "SENSOR SUELO: " + nombre + " | Tipo: " + tipoSensor + " | Profundidad: " + profundidad + "cm | Consumo: " + consumoElectrico + "W";
    }
    
    @Override
    protected String getDetalles() {
        return "Sensor de " + tipoSensor;
    }
}