// Ejercicio 5
// Un editor genera distintos tipos de documento (carta, factura, curriculum) segun lo que
// elige el usuario. El flujo de "crear, configurar y abrir" es identico para todos; solo
// cambia el documento concreto que se produce.
// Patron de diseno: Factory Method

public class Ejercicio05_FactoryMethod {

    // Producto
    interface Documento {
        void abrir();
    }

    static class Carta implements Documento {
        @Override
        public void abrir() { System.out.println("Abriendo una carta"); }
    }
    static class Factura implements Documento {
        @Override
        public void abrir() { System.out.println("Abriendo una factura"); }
    }
    static class Curriculum implements Documento {
        @Override
        public void abrir() { System.out.println("Abriendo un curriculum"); }
    }

    // El creador define el flujo comun y deja el "factory method" para las subclases
    abstract static class Editor {
        // este metodo de fabrica lo decide cada subclase
        abstract Documento crearDocumento();

        // flujo identico para todos los documentos
        public void nuevoDocumento() {
            Documento doc = crearDocumento();                   // crear
            System.out.println("Configurando el documento...");  // configurar
            doc.abrir();                                         // abrir
        }
    }

    static class EditorCarta extends Editor {
        @Override
        Documento crearDocumento() { return new Carta(); }
    }
    static class EditorFactura extends Editor {
        @Override
        Documento crearDocumento() { return new Factura(); }
    }
    static class EditorCurriculum extends Editor {
        @Override
        Documento crearDocumento() { return new Curriculum(); }
    }

    public static void main(String[] args) {
        // El flujo es el mismo; solo cambia el editor que elige el usuario
        new EditorCarta().nuevoDocumento();
        new EditorFactura().nuevoDocumento();
        new EditorCurriculum().nuevoDocumento();
    }
}
