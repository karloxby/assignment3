import java.awt.Graphics;

/**
 * Bridge: the part of DrawPanel that decides HOW a car is drawn.
 * DrawPanel gets one in its constructor, so the drawing style can vary
 * independently of DrawPanel itself.
 */

public interface CarRenderer {
    void draw(Graphics g, Car car);
}
