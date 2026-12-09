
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

		view.gasButton.addActionListener(e -> {
			gas(view.amount);
		});

		view.turboOnButton.addActionListener(e -> {
			turboOn();
		});

		view.turboOffButton.addActionListener(e -> {
			turboOff();
		});

		view.brakeButton.addActionListener(e -> {
			brake(view.amount);
		});

		view.startButton.addActionListener(e -> {
			startAllCars();
		});

		view.stopButton.addActionListener(e -> {
			stopAllCars();
		});

		view.leftButton.addActionListener(e -> {
			turnLeft();
		});

		view.rightButton.addActionListener(e -> {
			turnRight();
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

