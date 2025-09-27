import java.util.ArrayList;

public class Jugador {
    public String nombre;
    private ArrayList<Carta> mano;

    public Jugador(String nombre) {
        this.nombre = nombre;
        mano = new ArrayList<>();
    }

    public void recibirCartas(ArrayList<Carta> cartas) {
        mano.addAll(cartas);
    }

    public void descartarCarta(int indice) {
        if (indice >= 0 && indice < mano.size()) {
            mano.remove(indice);
        }
    }

    @Override
    public String toString() {
        return "Jugador: " + nombre + ", Cartas en mano: " + mano;
    }
}
