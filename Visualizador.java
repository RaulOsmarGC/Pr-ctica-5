public class Visualizador {

    // Este método solo dibuja las formas (cuerpo y símbolo) de una carta.
    public static void carta(Carta c, Posicion p) {
        // Dibuja el cuerpo blanco
        Rectangule cuerpoCarta = new Rectangule();
        cuerpoCarta.changeSize(80, 120);
        cuerpoCarta.changeColor("white");
        cuerpoCarta.moverEnCanva(p.getX(), p.getY());
        cuerpoCarta.makeVisible();

        // Dibuja el símbolo
        Posicion posSimbolo = new Posicion(p.getX() + 25, p.getY() + 40);
        switch (c.getFigura()) {
            case DIAMANTES:
                Diamante diamante = new Diamante();
                diamante.changeColor("red");
                diamante.moverEnCanva(p.getX() + 40, p.getY() + 50);
                diamante.makeVisible();
                break;
            case CORAZONES:
                Corazon corazon = new Corazon();
                corazon.dibujar(posSimbolo);
                break;
            case PICAS:
                Pica pica = new Pica();
                pica.dibujar(posSimbolo);
                break;
            case TREBOLES:
                Trebol trebol = new Trebol();
                trebol.dibujar(posSimbolo);
                break;
        }
    }

    public static void main(String[] args) {
        // --- PASO 1: Definir las cartas y sus posiciones ---
        Carta cartaCorazon = new Carta("A", Carta.Figura.CORAZONES);
        Posicion posCorazon = new Posicion(10, 20);

        Carta cartaPica = new Carta("J", Carta.Figura.PICAS);
        Posicion posPica = new Posicion(100, 20);

        Carta cartaTrebol = new Carta("Q", Carta.Figura.TREBOLES);
        Posicion posTrebol = new Posicion(190, 20);

        Carta cartaDiamante = new Carta("K", Carta.Figura.DIAMANTES);
        Posicion posDiamante = new Posicion(280, 20);

        // --- PASO 2: Dibujar TODAS LAS FORMAS (cuerpos y símbolos) ---
        Visualizador.carta(cartaCorazon, posCorazon);
        Visualizador.carta(cartaPica, posPica);
        Visualizador.carta(cartaTrebol, posTrebol);
        Visualizador.carta(cartaDiamante, posDiamante);

        // --- PASO 3: Dibujar TODO EL TEXTO (al final de todo) ---
        Canvas canvas = Canvas.getCanvas();

        // Texto para la carta de Corazones
        canvas.setForegroundColor("red");
        canvas.drawString(cartaCorazon.getValor(), posCorazon.getX() + 8, posCorazon.getY() + 20);

        // Texto para la carta de Picas
        canvas.setForegroundColor("black");
        canvas.drawString(cartaPica.getValor(), posPica.getX() + 8, posPica.getY() + 20);

        // Texto para la carta de Tréboles
        canvas.setForegroundColor("black");
        canvas.drawString(cartaTrebol.getValor(), posTrebol.getX() + 8, posTrebol.getY() + 20);

        // Texto para la carta de Diamantes
        canvas.setForegroundColor("red");
        canvas.drawString(cartaDiamante.getValor(), posDiamante.getX() + 8, posDiamante.getY() + 20);
    }
}