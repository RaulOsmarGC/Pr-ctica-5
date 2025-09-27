// Corazon.java
import java.awt.Polygon;

public class Corazon {

    private Circle circuloIzquierdo;
    private Circle circuloDerecho;

    public Corazon() {
        circuloIzquierdo = new Circle();
        circuloDerecho = new Circle();
    }

    public void dibujar(Posicion p) {
        // Círculo izquierdo
        circuloIzquierdo.changeSize(20);
        circuloIzquierdo.changeColor("red");
        circuloIzquierdo.moverEnCanva(p.getX(), p.getY());
        circuloIzquierdo.makeVisible();

        // Círculo derecho
        circuloDerecho.changeSize(20);
        circuloDerecho.changeColor("red");
        circuloDerecho.moverEnCanva(p.getX() + 15, p.getY());
        circuloDerecho.makeVisible();

        // Punta del corazón (usando un polígono para mayor precisión)
        Canvas canvas = Canvas.getCanvas();
        int[] xpoints = { p.getX() - 2, p.getX() + 32, p.getX() + 15 };
        int[] ypoints = { p.getY() + 15, p.getY() + 15, p.getY() + 35 };
        canvas.draw(this, "red", new Polygon(xpoints, ypoints, 3));
    }
}