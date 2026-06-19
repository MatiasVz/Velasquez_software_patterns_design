// Ejercicio 9
// Una plataforma de logistica debe usar el transportista adecuado (terrestre, maritimo o aereo)
// segun la ruta. La planificacion del envio es siempre la misma; lo unico que varia es el medio
// que se instancia.
// Patron de diseno: Factory Method

public class Ejercicio09_FactoryMethod {

    interface Transportista {
        void entregar();
    }

    static class Terrestre implements Transportista {
        @Override
        public void entregar() { System.out.println("Entregando por camion"); }
    }
    static class Maritimo implements Transportista {
        @Override
        public void entregar() { System.out.println("Entregando por barco"); }
    }
    static class Aereo implements Transportista {
        @Override
        public void entregar() { System.out.println("Entregando por avion"); }
    }

    abstract static class Logistica {
        // factory method: cada subclase decide que transportista crear
        abstract Transportista crearTransportista();

        // la planificacion del envio es siempre igual
        public void planificarEnvio() {
            Transportista t = crearTransportista();
            System.out.println("Planificando la ruta...");
            t.entregar();
        }
    }

    static class LogisticaTerrestre extends Logistica {
        @Override
        Transportista crearTransportista() { return new Terrestre(); }
    }
    static class LogisticaMaritima extends Logistica {
        @Override
        Transportista crearTransportista() { return new Maritimo(); }
    }
    static class LogisticaAerea extends Logistica {
        @Override
        Transportista crearTransportista() { return new Aereo(); }
    }

    public static void main(String[] args) {
        // La planificacion es la misma; solo cambia el transportista que se instancia
        new LogisticaTerrestre().planificarEnvio();
        new LogisticaMaritima().planificarEnvio();
        new LogisticaAerea().planificarEnvio();
    }
}
