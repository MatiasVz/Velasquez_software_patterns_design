// Ejercicio 3
// Tu sistema de facturacion usa una interfaz propia, pero debes integrar un servicio de
// validacion tributaria del gobierno con una firma y un formato de datos totalmente distintos,
// y no puedes modificar ese servicio.
// Patron de diseno: Adapter

public class Ejercicio03_Adapter {

    // La interfaz que espera nuestro sistema de facturacion
    interface ValidadorTributario {
        boolean validar(String ruc);
    }

    // El servicio del gobierno (no lo podemos modificar). Tiene otra firma y otro formato.
    static class ServicioGobierno {
        public int verificarContribuyente(long numeroIdentificacion) {
            // 1 = valido, 0 = invalido
            return numeroIdentificacion > 0 ? 1 : 0;
        }
    }

    // El adaptador traduce nuestra interfaz a la del servicio del gobierno
    static class AdaptadorGobierno implements ValidadorTributario {
        private final ServicioGobierno servicio = new ServicioGobierno();

        @Override
        public boolean validar(String ruc) {
            long numero = Long.parseLong(ruc);                       // adaptamos el formato (String -> long)
            int resultado = servicio.verificarContribuyente(numero); // adaptamos la firma
            return resultado == 1;                                   // adaptamos el resultado (int -> boolean)
        }
    }

    public static void main(String[] args) {
        ValidadorTributario validador = new AdaptadorGobierno();
        System.out.println("RUC valido? " + validador.validar("123456789"));
    }
}
