// Ejercicio 1
// En tu aplicacion hay un pool de conexiones a base de datos costoso de crear.
// Varios modulos lo necesitan y todos deben trabajar contra el mismo recurso compartido. Disenalo.
// Patron de diseno: Singleton

public class Ejercicio01_Singleton {

    // Esta clase representa el pool de conexiones (recurso compartido y unico)
    static class PoolConexiones {
        private static PoolConexiones instancia; // la unica instancia

        // constructor privado para que nadie pueda crear otro pool
        private PoolConexiones() {
            System.out.println("Creando el pool de conexiones (costoso)...");
        }

        // punto de acceso global: siempre devuelve la misma instancia
        public static PoolConexiones getInstancia() {
            if (instancia == null) {
                instancia = new PoolConexiones();
            }
            return instancia;
        }

        public void ejecutarConsulta(String sql) {
            System.out.println("Ejecutando: " + sql);
        }
    }

    public static void main(String[] args) {
        // Dos modulos distintos piden el pool
        PoolConexiones moduloA = PoolConexiones.getInstancia();
        PoolConexiones moduloB = PoolConexiones.getInstancia();

        moduloA.ejecutarConsulta("SELECT * FROM usuarios");
        moduloB.ejecutarConsulta("SELECT * FROM productos");

        // Comprobamos que es el mismo objeto compartido
        System.out.println("Es el mismo pool? " + (moduloA == moduloB));
    }
}
