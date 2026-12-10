
import java.awt.*;

public abstract class Car implements Movement {
	private static final int WIDTH = 100;
	private static final int HEIGHT = 60;
	
	private double enginePower;
	private int nrDoors;
	private Color color;
	private String modelName;

	private double x;
	private double y;
	private Direction direction;

	private double currentSpeed;

	public Car(double enginePower, int nrDoors, Color color, String modelName) {
		this.enginePower = enginePower;
		this.nrDoors = nrDoors;
		this.color = color;
		this.modelName = modelName;
		this.direction = Direction.UP;
	}

	public static int getWidth() { return WIDTH; }
	public static int getHeight() { return HEIGHT; }

	public double getEnginePower() {
		return enginePower;
	}
	
	public int getNrDoors() {
		return nrDoors;
	}

	public Color getColor() {
		return color;
	}
	public void setColor(Color clr) {
		color = clr;
	}

	public String getModelName() {
		return modelName;
	}

	public void startEngine() {
		currentSpeed = 0.1;
	}
	public void stopEngine() {
		currentSpeed = 0;
	}
	
	public double getCurrentSpeed() {
		return currentSpeed;
	}

	// every subclass must implement this method
	public abstract double speedFactor();

	private void incrementSpeed(double amount) {
		currentSpeed = getCurrentSpeed() + speedFactor() * amount;

		double maxSpeed = getEnginePower();
		if (currentSpeed > maxSpeed) {
			currentSpeed = maxSpeed;
		}
	}
	private void decrementSpeed(double amount) {
		currentSpeed = getCurrentSpeed() - speedFactor() * amount;

		if (currentSpeed < 0) {
			currentSpeed = 0;
		}
	}
	
	// limits how much speed can be increased or decreased
	private double clamp(double amount) {
		if (amount > 1) {
			amount = 1.0d;
		} else if (amount < 0) {
			amount = 0.0d;
		}

		return amount;
	}

	public void gas(double amount) {
		incrementSpeed(clamp(amount));
	}
	public void brake(double amount) {
		decrementSpeed(clamp(amount));
	}

	public double getCurrentX() {
		return x;
	}
	public double getCurrentY() {
		return y;
	}
	public void setPosition(double x, double y) {
		this.x = x;
		this.y = y;
	}

	public Direction getCurrentDirection() {
		return direction;
	}

	public void setDirection(Direction direction) {
		this.direction = direction;
	}


	@Override
	public void move() {
		if (getCurrentDirection() == Direction.UP) {
			setPosition(x, y - getCurrentSpeed());
		} else if (getCurrentDirection() == Direction.LEFT) {
			setPosition(x - getCurrentSpeed(), y);
		} else if (getCurrentDirection() == Direction.DOWN) {
			setPosition(x, y + getCurrentSpeed());
		} else {
			setPosition(x + getCurrentSpeed(), y);
		}
	}

	@Override
	public void turnLeft() {
		if (getCurrentDirection() == Direction.UP) {
			direction = Direction.LEFT;
		} else if (getCurrentDirection() == Direction.LEFT) {
			direction = Direction.DOWN;
		} else if (getCurrentDirection() == Direction.DOWN) {
			direction = Direction.RIGHT;
		} else {
			direction = Direction.UP;
		}
	}

	@Override
	public void turnRight() {
		if (getCurrentDirection() == Direction.UP) {
			direction = Direction.RIGHT;
		} else if (getCurrentDirection() == Direction.LEFT) {
			direction = Direction.UP;
		} else if (getCurrentDirection() == Direction.DOWN) {
			direction = Direction.LEFT;
		} else {
			direction = Direction.DOWN;
		}
	}

	public void reverseDirection(){
		turnRight();
		turnRight();
	}
}

