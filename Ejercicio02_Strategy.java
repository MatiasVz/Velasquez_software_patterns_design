// Ejercicio 2
// Una tienda calcula el precio final aplicando promociones que cambian por temporada
// (Black Friday, 2x1, sin promo). Marketing quiere poder anadir promos nuevas sin reescribir el checkout.
// Patron de diseno: Strategy

public class Ejercicio02_Strategy {

    // La estrategia: cada promocion sabe como calcular el precio final
    interface Promocion {
        double aplicar(double precio);
    }

    static class SinPromo implements Promocion {
        @Override
        public double aplicar(double precio) {
            return precio;
        }
    }

    static class BlackFriday implements Promocion {
        @Override
        public double aplicar(double precio) {
            return precio * 0.7; // 30% de descuento
        }
    }

    static class DosPorUno implements Promocion {
        @Override
        public double aplicar(double precio) {
            return precio / 2; // pagas la mitad
        }
    }

    // El checkout no cambia aunque marketing agregue promos nuevas
    static class Checkout {
        private final Promocion promo;

        public Checkout(Promocion promo) {
            this.promo = promo;
        }

        public void cobrar(double precio) {
            System.out.println("Precio final: " + promo.aplicar(precio));
        }
    }

    public static void main(String[] args) {
        new Checkout(new BlackFriday()).cobrar(100);
        new Checkout(new DosPorUno()).cobrar(100);
        new Checkout(new SinPromo()).cobrar(100);
    }
}
