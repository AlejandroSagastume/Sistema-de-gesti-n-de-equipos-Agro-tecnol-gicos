import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {
    private GestorDispositivos gestor;
    private Scanner sc = new Scanner(System.in);
    private boolean activo = true;
    
    public MenuPrincipal(GestorDispositivos gestor) {
        this.gestor = gestor;
    }
    
    public void ejecutar() {
        while (activo) {
            FormateadorSalida.mostrarEncabezado("MENÚ PRINCIPAL");
            System.out.println("1. Listar todos");
            System.out.println("2. Buscar por ID");
            System.out.println("3. Buscar por nombre");
            System.out.println("4. Ordenar por consumo");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            
            String opcion = sc.nextLine();
            
            switch (opcion) {
                case "1":
                    FormateadorSalida.mostrarEncabezado("LISTADO COMPLETO");
                    gestor.listarTodos();
                    break;
                case "2":
                    System.out.print("Ingrese ID: ");
                    gestor.mostrarDetalles(sc.nextLine());
                    break;
                case "3":
                    System.out.print("Ingrese nombre: ");
                    List<Dispositivo> resultado = gestor.buscar(sc.nextLine(), true);
                    if (resultado != null && !resultado.isEmpty()) {
                        for (Dispositivo d : resultado) {
                            System.out.println(d.toString());
                        }
                    } else {
                        FormateadorSalida.mostrarError("No encontrado");
                    }
                    break;
                case "4":
                    gestor.ordenarPorConsumo();
                    FormateadorSalida.mostrarEncabezado("ORDENADO POR CONSUMO");
                    gestor.listarTodos();
                    break;
                case "5":
                    activo = false;
                    FormateadorSalida.mostrarExito("¡Hata la proxima mi buen amigo, Dios te bendiga!");
                    break;
                default:
                    FormateadorSalida.mostrarError("Opción inválida");
            }
        }
    }
}