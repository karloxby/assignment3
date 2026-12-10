import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;

public class ImageRenderer implements CarRenderer {
    private final Map<String, BufferedImage> images = new HashMap<>();
    // used for cars that have no picture
    private final CarRenderer fallback = new BoxRenderer();

    public ImageRenderer() {
        loadImage("Volvo240", "pics/Volvo240.jpg");
        loadImage("Saab95", "pics/Saab95.jpg");
	loadImage("Scania", "pics/Scania.jpg");
    }

    private void loadImage(String modelName, String path) {
        try (InputStream in = ImageRenderer.class.getResourceAsStream(path)) {
            if (in != null) {
                images.put(modelName, ImageIO.read(in));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void draw(Graphics g, Car car) {
        BufferedImage image = images.get(car.getModelName());

        if (image == null) {
            fallback.draw(g, car);
            return;
        }

        int x = (int) Math.round(car.getCurrentX());
        int y = (int) Math.round(car.getCurrentY());
        g.drawImage(image, x, y, Car.getWidth(), Car.getHeight(), null);
    }
}
