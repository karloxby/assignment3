
public class CarFactory {
	public static Car createSaab95(int x, int y) {
		Saab95 saab = new Saab95();
		saab.setPosition(x, y);

		return saab;
	}

	public static Car createVolvo240(int x, int y) {
		Volvo240 volvo = new Volvo240();
		volvo.setPosition(x, y);

		return volvo;
	}

	public static Car createScania(int x, int y) {
		Scania scania = new Scania();
		scania.setPosition(x, y);

		return scania;
	}
}

