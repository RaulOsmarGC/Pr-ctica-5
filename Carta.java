public class Carta {
    private String valor;
    private Figura figura;

    public enum Figura {
        CORAZONES, DIAMANTES, TREBOLES, PICAS
    }

    public Carta(String valor, Figura figura) {
        this.valor = valor;
        this.figura = figura;
    }

    public String getValor() {
        return valor;
    }

    public Figura getFigura() {
        return figura;
    }

    @Override
    public String toString() {
        return valor + " de " + figura;
    }
}
