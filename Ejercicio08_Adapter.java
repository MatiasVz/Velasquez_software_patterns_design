// Ejercicio 8
// Quieres reutilizar una libreria de graficos antigua que dibuja con metodos drawLine y
// drawCircle, pero tu aplicacion nueva trabaja con objetos que exponen render().
// Patron de diseno: Adapter

public class Ejercicio08_Adapter {

    // La interfaz nueva que usa nuestra app
    interface Figura {
        void render();
    }

    // La libreria antigua (no la cambiamos)
    static class LibreriaGraficaAntigua {
        public void drawLine() { System.out.println("Dibujando una linea (libreria antigua)"); }
        public void drawCircle() { System.out.println("Dibujando un circulo (libreria antigua)"); }
    }

    // El adaptador hace que la libreria antigua se vea como una Figura con render()
    static class AdaptadorCirculo implements Figura {
        private final LibreriaGraficaAntigua libreria = new LibreriaGraficaAntigua();

        @Override
        public void render() {
            libreria.drawCircle(); // traducimos render() -> drawCircle()
        }
    }

    static class AdaptadorLinea implements Figura {
        private final LibreriaGraficaAntigua libreria = new LibreriaGraficaAntigua();

        @Override
        public void render() {
            libreria.drawLine(); // traducimos render() -> drawLine()
        }
    }

    public static void main(String[] args) {
        Figura circulo = new AdaptadorCirculo();
        Figura linea = new AdaptadorLinea();

        circulo.render();
        linea.render();
    }
}
