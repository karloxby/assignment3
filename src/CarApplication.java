
void main() {
	CarModel model = new CarModel();

	model.addCar(CarFactory.createVolvo240());
	model.addCar(CarFactory.createSaab95());

	CarView view = new CarView("CarApplication", model.getCars());
	CarController controller = new CarController(model, view);

	// TODO Observer goes here

	controller.startTimer();
}

