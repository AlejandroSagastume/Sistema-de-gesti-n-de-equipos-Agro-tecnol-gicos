import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Catalogo {
    private List<Dispositivo> dispositivos = new ArrayList<>();
    
    public void cargarDispositivos() {
        dispositivos.add(new SensorSuelo("S001", "Sensor Humedad A", "AgroTech", 2.5, "humedad", 15));
        dispositivos.add(new SensorSuelo("S002", "Sensor pH B", "SoilSense", 2.3, "pH", 20));
        dispositivos.add(new SensorSuelo("S003", "Sensor Nitrógeno C", "NutrientPro", 2.1, "nitrógeno", 10));
        
        dispositivos.add(new EstacionMeteorologica("E001", "Estación Principal", "WeatherTech", 5.0));
        dispositivos.add(new EstacionMeteorologica("E002", "Estación Secundaria", "ClimaControl", 4.8));
        
        dispositivos.add(new CamaraTermica("C001", "Cámara Térmica", "ThermalVision", 3.2, "640x480"));
        
        dispositivos.add(new DronMonitoreo("D001", "Dron Monitoreo", "DroneInc", 6.5, "20MP", 120, 35));
        
        dispositivos.add(new SensorGenerico("S004", "Sensor Luz", "SensorPro", 1.5, "Luminosidad"));
        
        dispositivos.add(new ValvulaRiego("V001", "Válvula A", "RiegoTech", 1.2, 2, "latón", 10));
        dispositivos.add(new ValvulaRiego("V002", "Válvula B", "AquaControl", 1.2, 1.5, "PVC", 8));
        
        dispositivos.add(new SistemaRiego("R001", "Sistema Riego A", "AquaSmart", 4.5, "aspersión", 2.5, 3.5));
        dispositivos.add(new SistemaRiego("R002", "Sistema Riego B", "DripFlow", 3.8, "goteo", 1.8, 2.5));
        
        dispositivos.add(new BombaInteligente("B001", "Bomba Principal", "PumpTech", 7.5, 10, 5));
        dispositivos.add(new BombaInteligente("B002", "Bomba Secundaria", "HydroFlow", 5.5, 7, 3.5));
        
        dispositivos.add(new DronAspersor("D002", "Dron Aspersor", "DroneAg", 8.5, 5, 15));
        
        dispositivos.add(new EstacionAvanzada("EA01", "Estación Avanzada", "SmartAg", 6.8));
    }
    
    public List<Dispositivo> obtenerTodos() {
        return new ArrayList<>(dispositivos);
    }
    
    public Dispositivo obtenerPorID(String id) {
        for (Dispositivo d : dispositivos) {
            if (d.getId().equalsIgnoreCase(id)) return d;
        }
        return null;
    }
    
    public List<Dispositivo> obtenerPorNombre(String nombre) {
        List<Dispositivo> resultado = new ArrayList<>();
        for (Dispositivo d : dispositivos) {
            if (d.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultado.add(d);
            }
        }
        return resultado;
    }
    
    public void ordenarPorConsumo() {
        Collections.sort(dispositivos);
    }
    
    public int contar() {
        return dispositivos.size();
    }
}