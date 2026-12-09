import java.awt.*;
import javax.swing.*;
import java.util.List;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel {
    private final List<Car> cars;
    // Bridge: how each car is drawn is decided by the renderer
    private final CarRenderer renderer;

    // Initializes the panel with the cars to draw and how to draw them
    public DrawPanel(int x, int y, List<Car> cars, CarRenderer renderer) {
        this.cars = cars;
        this.renderer = renderer;
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Car car : cars) {
            renderer.draw(g, car);
        }
    }
}
