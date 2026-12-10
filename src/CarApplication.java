
void main() {
	int width = 800;
	int height = 560;

	CarModel model = new CarModel(width, height);

	model.addCar(CarFactory.createVolvo240());
	model.addCar(CarFactory.createSaab95());

	CarView view = new CarView("CarApplication", model.getCars(), width, height, new ImageRenderer());
	CarController controller = new CarController(model, view);

	// model.addObserver(view);  // TODO: turn on when Observer is merged

	controller.startTimer();
}

