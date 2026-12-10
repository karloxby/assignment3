
import java.awt.*;

public class Scania extends Car {
	Scania() {
		super(80, 2, Color.blue, "Scania");
		stopEngine();
	}

	@Override
	public double speedFactor() {
		return getEnginePower() * 0.01;
	}
}

