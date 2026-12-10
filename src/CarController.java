
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Represents the Controller of the MVC-pattern.
 */

public class CarController {
	private final int delay = 50;
	private final Timer timer = new Timer(delay, new TimerListener());

	private final CarModel model;
	private final CarView view;

	CarController(CarModel model, CarView view) {
		this.model = model;
		this.view = view;

		view.addGasListener(e -> {
			gas(view.getAmount());
		});

		view.addTurboOnListener(e -> {
			turboOn();
		});

		view.addTurboOffListener(e -> {
			turboOff();
		});

		view.addBrakeListener(e -> {
			brake(view.getAmount());
		});

		view.addStartListener(e -> {
			startAllCars();
		});

		view.addStopListener(e -> {
			stopAllCars();
		});

		view.addLeftListener(e -> {
			turnLeft();
		});

		view.addRightListener(e -> {
			turnRight();
		});

		view.addAddCarListener(e -> {
			model.addCar(1);
		});

		view.addRemoveCarListener(e -> {
			model.removeCar();
		});
	}

	private class TimerListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			model.move();
		}
	}

	public void startTimer() {
		timer.start();
	}

	void gas(int amount) {
		model.gas(amount / 100.0d);
	}

	void brake(int amount) {
		model.brake(amount / 100.0d);
	}

	void startAllCars() {
		model.startEngine();
	}

	void stopAllCars() {
		model.stopEngine();
	}

	void turnLeft() {
		model.turnLeft();
	}

	void turnRight() {
		model.turnRight();
	}

	void turboOn() {
		model.turboOn();
	}

	void turboOff() {
		model.turboOff();
	}
}

