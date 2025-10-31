public class Main {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
        catalogo.cargarDispositivos();
        
        GestorDispositivos gestor = new GestorDispositivos(catalogo);
        MenuPrincipal menu = new MenuPrincipal(gestor);
        
        menu.ejecutar();
    }
}