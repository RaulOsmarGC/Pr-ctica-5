// Pica.java
import java.awt.Polygon;

public class Pica {
    
    private Circle circuloIzquierdo;
    private Circle circuloDerecho;
    private Triangle trianguloInvertido; // Usaremos un triángulo invertido
    private Rectangule tallo;

    public Pica() {
        circuloIzquierdo = new Circle();
        circuloDerecho = new Circle();
        tallo = new Rectangule();
        // Para la pica, necesitamos un triángulo que apunte hacia arriba.
        // La clase Triangle por defecto apunta hacia abajo, así que vamos a crear una forma personalizada aquí.
        // No crearemos una clase nueva, sino un polígono directamente en el método dibujar.
    }

    public void dibujar(Posicion p) {
        // Círculo izquierdo
        circuloIzquierdo.changeSize(20);
        circuloIzquierdo.changeColor("black");
        circuloIzquierdo.moverEnCanva(p.getX(), p.getY() + 10);
        circuloIzquierdo.makeVisible();

        // Círculo derecho
        circuloDerecho.changeSize(20);
        circuloDerecho.changeColor("black");
        circuloDerecho.moverEnCanva(p.getX() + 15, p.getY() + 10);
        circuloDerecho.makeVisible();

        // Punta de la pica (Triángulo invertido que apunta hacia arriba)
        Canvas canvas = Canvas.getCanvas();
        int[] xpoints = { p.getX() + 15, p.getX() - 2, p.getX() + 32 };
        // --- ESTA LÍNEA ES LA CORRECCIÓN ---
        int[] ypoints = { p.getY(), p.getY() + 15, p.getY() + 15 };
        canvas.draw(this, "black", new Polygon(xpoints, ypoints, 3));

        // Tallo
        tallo.changeSize(20, 8);
        tallo.changeColor("black");
        tallo.moverEnCanva(p.getX() + 8, p.getY() + 25);
        tallo.makeVisible();
    }
}