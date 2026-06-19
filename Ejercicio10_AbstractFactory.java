// Ejercicio 10
// Un sistema multiplataforma debe generar controles de interfaz (botones, checkboxes, menus)
// que se vean nativos en Windows, macOS y Linux, garantizando que nunca se mezclen estilos
// de distintos sistemas operativos.
// Patron de diseno: Abstract Factory

public class Ejercicio10_AbstractFactory {

    // Productos
    interface Boton { void dibujar(); }
    interface Checkbox { void dibujar(); }
    interface Menu { void dibujar(); }

    // Windows
    static class BotonWindows implements Boton {
        @Override
        public void dibujar() { System.out.println("Boton estilo Windows"); }
    }
    static class CheckboxWindows implements Checkbox {
        @Override
        public void dibujar() { System.out.println("Checkbox estilo Windows"); }
    }
    static class MenuWindows implements Menu {
        @Override
        public void dibujar() { System.out.println("Menu estilo Windows"); }
    }

    // macOS
    static class BotonMac implements Boton {
        @Override
        public void dibujar() { System.out.println("Boton estilo macOS"); }
    }
    static class CheckboxMac implements Checkbox {
        @Override
        public void dibujar() { System.out.println("Checkbox estilo macOS"); }
    }
    static class MenuMac implements Menu {
        @Override
        public void dibujar() { System.out.println("Menu estilo macOS"); }
    }

    // La fabrica abstracta crea controles de un solo sistema operativo
    interface FabricaUI {
        Boton crearBoton();
        Checkbox crearCheckbox();
        Menu crearMenu();
    }

    static class FabricaWindows implements FabricaUI {
        @Override
        public Boton crearBoton() { return new BotonWindows(); }
        @Override
        public Checkbox crearCheckbox() { return new CheckboxWindows(); }
        @Override
        public Menu crearMenu() { return new MenuWindows(); }
    }

    static class FabricaMac implements FabricaUI {
        @Override
        public Boton crearBoton() { return new BotonMac(); }
        @Override
        public Checkbox crearCheckbox() { return new CheckboxMac(); }
        @Override
        public Menu crearMenu() { return new MenuMac(); }
    }

    // Una sola fabrica garantiza que no se mezclen estilos de distintos SO
    static void crearInterfaz(FabricaUI fabrica) {
        fabrica.crearBoton().dibujar();
        fabrica.crearCheckbox().dibujar();
        fabrica.crearMenu().dibujar();
    }

    public static void main(String[] args) {
        System.out.println("== Interfaz en Windows ==");
        crearInterfaz(new FabricaWindows());

        System.out.println("== Interfaz en macOS ==");
        crearInterfaz(new FabricaMac());
    }
}
