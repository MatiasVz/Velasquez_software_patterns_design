// Ejercicio 4
// Tu app debe poder desplegarse tanto en AWS como en Azure. Cada nube ofrece su propio
// almacenamiento, su cola de mensajes y su base de datos, y bajo ninguna circunstancia
// deben combinarse piezas de proveedores distintos.
// Patron de diseno: Abstract Factory

public class Ejercicio04_AbstractFactory {

    // Productos
    interface Almacenamiento { void guardar(); }
    interface Cola { void enviar(); }
    interface BaseDatos { void consultar(); }

    // Productos de AWS
    static class AlmacenamientoAWS implements Almacenamiento {
        @Override
        public void guardar() { System.out.println("Guardando en AWS S3"); }
    }
    static class ColaAWS implements Cola {
        @Override
        public void enviar() { System.out.println("Enviando con AWS SQS"); }
    }
    static class BaseDatosAWS implements BaseDatos {
        @Override
        public void consultar() { System.out.println("Consultando en AWS RDS"); }
    }

    // Productos de Azure
    static class AlmacenamientoAzure implements Almacenamiento {
        @Override
        public void guardar() { System.out.println("Guardando en Azure Blob"); }
    }
    static class ColaAzure implements Cola {
        @Override
        public void enviar() { System.out.println("Enviando con Azure Queue"); }
    }
    static class BaseDatosAzure implements BaseDatos {
        @Override
        public void consultar() { System.out.println("Consultando en Azure SQL"); }
    }

    // La fabrica abstracta: crea familias completas de una sola nube
    interface FabricaNube {
        Almacenamiento crearAlmacenamiento();
        Cola crearCola();
        BaseDatos crearBaseDatos();
    }

    static class FabricaAWS implements FabricaNube {
        @Override
        public Almacenamiento crearAlmacenamiento() { return new AlmacenamientoAWS(); }
        @Override
        public Cola crearCola() { return new ColaAWS(); }
        @Override
        public BaseDatos crearBaseDatos() { return new BaseDatosAWS(); }
    }

    static class FabricaAzure implements FabricaNube {
        @Override
        public Almacenamiento crearAlmacenamiento() { return new AlmacenamientoAzure(); }
        @Override
        public Cola crearCola() { return new ColaAzure(); }
        @Override
        public BaseDatos crearBaseDatos() { return new BaseDatosAzure(); }
    }

    // Usamos la fabrica elegida sin saber de que nube es: nunca se mezclan proveedores
    static void desplegar(FabricaNube fabrica) {
        fabrica.crearAlmacenamiento().guardar();
        fabrica.crearCola().enviar();
        fabrica.crearBaseDatos().consultar();
    }

    public static void main(String[] args) {
        System.out.println("== Desplegando en AWS ==");
        desplegar(new FabricaAWS());

        // Cambiando solo la fabrica desplegamos en Azure
        System.out.println("== Desplegando en Azure ==");
        desplegar(new FabricaAzure());
    }
}
