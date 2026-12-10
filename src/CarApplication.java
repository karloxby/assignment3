
void main() {
	int width = 800;
	int height = 560;

	CarModel model = new CarModel(width, height);
	
	// initialise app with 3 cars
	model.addCar(3);

	CarView view = new CarView("CarApplication", model.getCars(), width, height);
	CarController controller = new CarController(model, view);

	// TODO Observer goes here

	controller.startTimer();
}

