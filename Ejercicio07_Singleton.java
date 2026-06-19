// Ejercicio 7
// Necesitas un registro central de metricas (contadores y tiempos) que toda la aplicacion
// alimente y del que exista un unico punto de verdad accesible globalmente.
// Patron de diseno: Singleton

import java.util.HashMap;
import java.util.Map;

public class Ejercicio07_Singleton {

    static class RegistroMetricas {
        private static RegistroMetricas instancia;          // unico punto de verdad
        private final Map<String, Integer> contadores = new HashMap<>();

        private RegistroMetricas() { }

        public static RegistroMetricas getInstancia() {
            if (instancia == null) {
                instancia = new RegistroMetricas();
            }
            return instancia;
        }

        public void incrementar(String nombre) {
            contadores.put(nombre, contadores.getOrDefault(nombre, 0) + 1);
        }

        public void mostrar() {
            System.out.println(contadores);
        }
    }

    public static void main(String[] args) {
        // Distintas partes de la app alimentan el mismo registro
        RegistroMetricas.getInstancia().incrementar("logins");
        RegistroMetricas.getInstancia().incrementar("logins");
        RegistroMetricas.getInstancia().incrementar("errores");

        RegistroMetricas.getInstancia().mostrar();
    }
}
