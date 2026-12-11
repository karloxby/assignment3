
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/**
 * Represents the Model of the MVC-pattern.
 */

public class CarModel {
	private final List<Car> cars = new ArrayList<>();
	private final List<Observer> observers = new ArrayList<>();

	public void addObserver(Observer observer) {
		observers.add(observer);
	}

	public void removeObserver(Observer observer) {
		observers.remove(observer);
	}

	private void notifyObservers() {
		for (Observer observer : observers) {
			observer.update();
		}
	}

	private final int width;
	private final int height;

	CarModel(int width, int height) {
		this.width = width;
		this.height = height;
	}

	void addCar(int carAmount) {
		if (getCars().size() < 10) {
			Random r = new Random();

			for (int position = 0; position < carAmount; position++) {
				if (cars.size() >= 10) {
					break;
				}

				int randomCar = r.nextInt(3);  // hard coded value

				int x = r.nextInt(width - Car.getWidth());
				int y = r.nextInt(height - Car.getHeight());

				if (randomCar == 0) {
					cars.add(CarFactory.createVolvo240(x, y));
				} else if (randomCar == 1) {
					cars.add(CarFactory.createSaab95(x, y));
				} else {
					cars.add(CarFactory.createScania(x, y));
				}
			}
			notifyObservers();
		}
	}

	void removeCar() {
		if (getCars().size() > 0) {
			// removes the last element
			cars.remove(getCars().size() - 1);
			notifyObservers();
		}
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
		notifyObservers();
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

