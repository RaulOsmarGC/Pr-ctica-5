// Trebol.java
public class Trebol {
    
    private Circle circuloSuperior;
    private Circle circuloIzquierdo;
    private Circle circuloDerecho;
    private Rectangule tallo;

    public Trebol() {
        circuloSuperior = new Circle();
        circuloIzquierdo = new Circle();
        circuloDerecho = new Circle();
        tallo = new Rectangule();
    }

    public void dibujar(Posicion p) {
        // Círculo superior
        circuloSuperior.changeSize(18);
        circuloSuperior.changeColor("black");
        circuloSuperior.moverEnCanva(p.getX() + 7, p.getY());
        circuloSuperior.makeVisible();
        
        // Círculo izquierdo
        circuloIzquierdo.changeSize(18);
        circuloIzquierdo.changeColor("black");
        circuloIzquierdo.moverEnCanva(p.getX(), p.getY() + 10);
        circuloIzquierdo.makeVisible();

        // Círculo derecho
        circuloDerecho.changeSize(18);
        circuloDerecho.changeColor("black");
        circuloDerecho.moverEnCanva(p.getX() + 15, p.getY() + 10);
        circuloDerecho.makeVisible();

        // Tallo
        tallo.changeSize(20, 6);
        tallo.changeColor("black");
        tallo.moverEnCanva(p.getX() + 10, p.getY() + 20);
        tallo.makeVisible();
    }
}