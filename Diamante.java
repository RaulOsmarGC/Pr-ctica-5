// Diamante.java
import java.awt.*;

public class Diamante {
    private int height;
    private int width;
    private int xPosition;
    private int yPosition;
    private String color;
    private boolean isVisible;

    public Diamante() {
        height = 20;
        width = 15;
        xPosition = 0;
        yPosition = 0;
        color = "red";
        isVisible = false;
    }

    public void makeVisible() {
        isVisible = true;
        draw();
    }

    public void makeInvisible() {
        erase();
        isVisible = false;
    }

    public void changeColor(String newColor) {
        color = newColor;
        draw();
    }

    public void moverEnCanva(int newX, int newY) {
        erase();
        xPosition = newX;
        yPosition = newY;
        draw();
    }

    private void draw() {
        if (isVisible) {
            Canvas canvas = Canvas.getCanvas();
            // Un diamante es un polígono con 4 puntos
            int[] xpoints = { xPosition, xPosition + (width / 2), xPosition, xPosition - (width / 2) };
            int[] ypoints = { yPosition, yPosition + (height / 2), yPosition + height, yPosition + (height / 2) };
            canvas.draw(this, color, new Polygon(xpoints, ypoints, 4));
        }
    }

    private void erase() {
        if (isVisible) {
            Canvas canvas = Canvas.getCanvas();
            canvas.erase(this);
        }
    }
}