import java.util.List;

public class GestorDispositivos {
    private Catalogo catalogo;
    
    public GestorDispositivos(Catalogo catalogo) {
        this.catalogo = catalogo;
    }
    
    public void listarTodos() {
        for (Dispositivo d : catalogo.obtenerTodos()) {
            System.out.println(d.toString() + " | " + getCapacidades(d));
        }
    }
    
    public Dispositivo buscar(String id) {
        return catalogo.obtenerPorID(id);
    }
    
    public List<Dispositivo> buscar(String nombre, boolean porNombre) {
        return porNombre ? catalogo.obtenerPorNombre(nombre) : null;
    }
    
    public void ordenarPorConsumo() {
        catalogo.ordenarPorConsumo();
    }
    
    public void mostrarDetalles(String id) {
        Dispositivo d = catalogo.obtenerPorID(id);
        if (d != null) System.out.println(d.getInfo());
        else System.out.println("No encontrado");
    }
    
    private String getCapacidades(Dispositivo d) {
        StringBuilder sb = new StringBuilder("[");
        if (d instanceof Medible) sb.append("M");
        if (d instanceof Accionable) sb.append("A");
        if (d instanceof Registrable) sb.append("R");
        sb.append("]");
        return sb.toString();
    }
}