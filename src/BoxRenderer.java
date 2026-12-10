import java.awt.Color;
import java.awt.Graphics;

public class BoxRenderer implements CarRenderer {
    @Override
    public void draw(Graphics g, Car car) {
        int x = (int) Math.round(car.getCurrentX());
        int y = (int) Math.round(car.getCurrentY());

        g.setColor(car.getColor());
        g.fillRect(x, y, Car.getWidth(), Car.getHeight());
        g.setColor(Color.white);
        g.drawString(car.getModelName(), x + 5, y + 20);
    }
}
