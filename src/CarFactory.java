
public class CarFactory {
	public static Car createSaab95() {
		Saab95 saab = new Saab95();
		saab.setPosition(0, 150);

		return saab;
	}

	public static Car createVolvo240() {
		Volvo240 volvo = new Volvo240();

		return volvo;
	}
}

