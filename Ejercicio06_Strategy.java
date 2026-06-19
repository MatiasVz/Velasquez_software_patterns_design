// Ejercicio 6
// En un videojuego, los enemigos pueden comportarse de forma agresiva, defensiva o aleatoria,
// y ese comportamiento debe poder cambiar mientras la partida esta en curso.
// Patron de diseno: Strategy

public class Ejercicio06_Strategy {

    // La estrategia de comportamiento
    interface Comportamiento {
        void actuar();
    }

    static class Agresivo implements Comportamiento {
        @Override
        public void actuar() { System.out.println("El enemigo ataca con todo"); }
    }
    static class Defensivo implements Comportamiento {
        @Override
        public void actuar() { System.out.println("El enemigo se protege"); }
    }
    static class Aleatorio implements Comportamiento {
        @Override
        public void actuar() { System.out.println("El enemigo hace algo al azar"); }
    }

    static class Enemigo {
        private Comportamiento comportamiento;

        public Enemigo(Comportamiento comportamiento) {
            this.comportamiento = comportamiento;
        }

        // permite cambiar el comportamiento en plena partida
        public void cambiarComportamiento(Comportamiento nuevo) {
            this.comportamiento = nuevo;
        }

        public void jugarTurno() {
            comportamiento.actuar();
        }
    }

    public static void main(String[] args) {
        Enemigo enemigo = new Enemigo(new Defensivo());
        enemigo.jugarTurno();

        // cambia mientras la partida sigue
        enemigo.cambiarComportamiento(new Agresivo());
        enemigo.jugarTurno();

        enemigo.cambiarComportamiento(new Aleatorio());
        enemigo.jugarTurno();
    }
}
