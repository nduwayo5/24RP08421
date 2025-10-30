import java.awt.*;
import java.awt.event.*;

// Define Shape interface
interface Shape {
    void draw(Graphics g); // Method to draw the shape
}

// Implement Shape interface with Circle class
class Circle implements Shape {
    int x, y, radius;

    public Circle(int x, int y, int radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(Color.green);
        g.fillOval(x, y, radius, radius); // Draw filled circle
    }
}

// Main frame to display shape
public class ShapeAWT_24rp08421 extends Frame {

    Circle circle; // Shape object

    public ShapeAWT_24rp08421() {
        setTitle("Shape Interface Example - 24rp08421");
        setSize(400, 400);
        setLayout(null); // Use null layout

        // Create Circle
        circle = new Circle(100, 100, 150);

        // Handle window closing
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    // Paint method to draw shapes
    public void paint(Graphics g) {
        circle.draw(g); // Call draw method of Circle
    }

    public static void main(String[] args) {
        new ShapeAWT_24rp08421();
    }
}
