
import java.util.List;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Represents the View of the MVC-pattern.
 **/

/**
 * TODO
 * - observer interface
 * - clean up imports and attributes (redundancy)
 */

public class CarView implements Observer {
	private final int width;
	private final int height;

	private String title;

	private final JFrame frame;
	private final ButtonPanel buttonPanel; 
	private final DrawPanel drawPanel;


	CarView(String title, List<Car> cars, int width, int height, CarRenderer renderer) {
		this.width = width;
		this.height = height;

		this.title = title;
		this.frame = new JFrame(title);
		this.buttonPanel = new ButtonPanel(width);
		this.drawPanel = new DrawPanel(width, height, cars, renderer);

		initComponents(title);
	}

	int getAmount() {
		return buttonPanel.getAmount();
	}

	void addGasListener(ActionListener listener) {
		buttonPanel.addGasListener(listener);
	}

	void addBrakeListener(ActionListener listener) {
		buttonPanel.addBrakeListener(listener);
	}

	void addLeftListener(ActionListener listener) {
		buttonPanel.addLeftListener(listener);
	}

	void addRightListener(ActionListener listener) {
		buttonPanel.addRightListener(listener);
	}

	void addTurboOnListener(ActionListener listener) {
		buttonPanel.addTurboOnListener(listener);
	}

	void addTurboOffListener(ActionListener listener) {
		buttonPanel.addTurboOffListener(listener);
	}

	void addStartListener(ActionListener listener) {
		buttonPanel.addStartListener(listener);
	}

	void addStopListener(ActionListener listener) {
		buttonPanel.addStopListener(listener);
	}

	void addAddCarListener(ActionListener listener) {
		buttonPanel.addAddCarListener(listener);
	}

	void addRemoveCarListener(ActionListener listener) {
		buttonPanel.addRemoveCarListener(listener);
	}

	private void initComponents(String title) {
		frame.setTitle(title);
		frame.setPreferredSize(new Dimension(width, height + 240));
		frame.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

		frame.add(drawPanel);

		frame.add(buttonPanel);

		frame.pack();

		Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
		
		frame.setLocation(
			dim.width/2 - frame.getSize().width/2, 
			dim.height/2 - frame.getSize().height/2
		);

		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}

	@Override
	public void update() {
		drawPanel.repaint();
	}
}

