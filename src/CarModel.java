
import java.util.List;
import java.util.ArrayList;

/**
 * Represents the Model of the MVC-pattern.
 */

public class CarModel {
	private final List<Car> cars = new ArrayList<>();

	void addCar(Car car) {
		cars.add(car);
	}
	
	public List<Car> getCars() {
		return cars;
	}
	
	// TODO
	void move() {}
	void gas(double amount) {}
	void brake(double amount) {}
	void startEngine() {}
	void stopEngine() {}
	void turnLeft() {}
	void turnRight() {}
	void turboOn() {}
	void turboOff() {}
}

