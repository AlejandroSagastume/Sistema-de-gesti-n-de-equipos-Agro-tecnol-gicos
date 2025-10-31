public class FormateadorSalida {
    
    public static void mostrarEncabezado(String titulo) {
        System.out.println("\n-------------------------------------");
        System.out.println("' " + titulo + " '");
        System.out.println("----------------------------------------");
    }
    
    public static void mostrarLinea() {
        System.out.println("----------------------------------------");
    }
    
    public static void mostrarError(String msg) {
        System.out.println("ERROR: " + msg);
    }
    
    public static void mostrarExito(String msg) {
        System.out.println("✓ ÉXITO: " + msg);
    }
}