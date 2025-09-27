public class Juego {
    
    public static void main(String[] args) {
        Mazo mazo = new Mazo();
        mazo.barajar();

        Jugador jugador1 = new Jugador("Pepe");
        Jugador jugador2 = new Jugador("Toño");

        jugador1.recibirCartas(mazo.repartir(5));
        jugador2.recibirCartas(mazo.repartir(5));

        System.out.println(jugador1);
        System.out.println(jugador2);

        mazo.mostrarMazo();
    }

}
