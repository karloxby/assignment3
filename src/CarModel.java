
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Represents the Model of the MVC-pattern.
 */

public class CarModel {
	private final List<Car> cars = new ArrayList<>();

	private final int width;
	private final int height;

	CarModel(int width, int height) {
		this.width = width;
		this.height = height;
	}

	void addCar(Car car) {
		cars.add(car);
	}
	
	public List<Car> getCars() {
		return Collections.unmodifiableList(cars);
	}
	
	void move() {
		int maxX = width - Car.getWidth();
		int maxY = height - Car.getHeight();

		for (Car car : cars) {
			car.move();
			
			// collision logic
			if (car.getCurrentX() > maxX) {
				car.setPosition(maxX, car.getCurrentY());
				car.reverseDirection();
			} else if (car.getCurrentX() < 0) {
				car.setPosition(0, car.getCurrentY());
				car.reverseDirection();
			}

			if (car.getCurrentY() > maxY) {
				car.setPosition(car.getCurrentX(), maxY);
				car.reverseDirection();
			} else if (car.getCurrentY() < 0) {
				car.setPosition(car.getCurrentX(), 0);
				car.reverseDirection();
			}
		}
	}

	void gas(double amount) {
		for (Car car : cars) {
			car.gas(amount);
		}
	}

	void brake(double amount) {
		for (Car car : cars) {
			car.brake(amount);
		}
	}

	void startEngine() {
		for (Car car : cars) {
			car.startEngine();
		}
	}

	void stopEngine() {
		for (Car car : cars) {
			car.stopEngine();
		}
	}

	void turnLeft() {
		for (Car car : cars) {
			car.turnLeft();
		}
	}

	void turnRight() {
		for (Car car : cars) {
			car.turnRight();
		}
	}

	void turboOn() {
		for (Car car : cars) {
			if (car instanceof Turbo turbo) {
				turbo.setTurboOn();
			}
		}
	}

	void turboOff() {
		for (Car car : cars) {
			if (car instanceof Turbo turbo) {
				turbo.setTurboOff();
			}
		}
	}

}

