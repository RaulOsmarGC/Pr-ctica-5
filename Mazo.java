import java.util.ArrayList;
import java.util.Collections;

public class Mazo {
    private ArrayList<Carta> cartas;
    private ArrayList<Carta> pilaNoRepartidas;

    public Mazo() {
        cartas = new ArrayList<>();
        pilaNoRepartidas = new ArrayList<>();
        inicializar();
    }

    private void inicializar() {
        cartas.clear();
        String[] valores = {"A", "2", "3", "4", "5", "6", "7",
                            "8", "9", "10", "J", "Q", "K"};

        for (Carta.Figura figura : Carta.Figura.values()) {
            for (String valor : valores) {
                cartas.add(new Carta(valor, figura));
            }
        }
        pilaNoRepartidas.addAll(cartas);
    }

    public void barajar() {
        Collections.shuffle(pilaNoRepartidas);
    }

    public ArrayList<Carta> repartir(int cantidad) {
        ArrayList<Carta> mano = new ArrayList<>();
        for (int i = 0; i < cantidad && !pilaNoRepartidas.isEmpty(); i++) {
            mano.add(pilaNoRepartidas.remove(0));
        }
        return mano;
    }

    public void regresarCarta(Carta carta) {
        pilaNoRepartidas.add(carta);
    }

    public void mostrarMazo() {
        System.out.println("Cartas restantes en el mazo: " + pilaNoRepartidas.size());
    }
}
