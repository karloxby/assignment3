
import java.util.List;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Represents the View of the MVC-pattern.
 **/

/**
 * TODO
 * - move buttons and controls into buttonPanel
 * - provide access to events for controller
 * - observer interface
 * - clean up imports and attributes (redundancy)
 */

public class CarView {
	private final int width;
	private final int height;

	private String title;

	private final JFrame frame;
	private final ButtonPanel buttonPanel; 
	private final DrawPanel drawPanel;

	CarView(String title, List<Car> cars, int width, int height) {
		this.width = width;
		this.height = height;

		this.title = title;
		this.frame = new JFrame(title);
		this.buttonPanel = new ButtonPanel();
		this.drawPanel = new DrawPanel(width, height, cars, new ImageRenderer());

		initComponents(title);
	}

	JPanel controlPanel = new JPanel();
	JPanel gasPanel = new JPanel();
	JSpinner gasSpinner;

	int amount = 50;

	JLabel gasLabel = new JLabel("Amount");
	JButton gasButton = new JButton("Gas");
	JButton brakeButton = new JButton("Brake");
	JButton leftButton = new JButton("← Turn left ←");
	JButton rightButton = new JButton("→ Turn right →");
	JButton turboOnButton = new JButton("Saab Turbo on");
	JButton turboOffButton = new JButton("Saab Turbo off");
	JButton startButton = new JButton("Start all cars");
	JButton stopButton = new JButton("Stop all cars");
	
	private void initComponents(String title) {
		frame.setTitle(title);
		frame.setPreferredSize(new Dimension(width, height + 240));
		frame.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

		frame.add(drawPanel);
		
		// (initial value, min, max, step)
		SpinnerModel spinnerModel = new SpinnerNumberModel(amount, 0, 100, 1);
		gasSpinner = new JSpinner(spinnerModel);
		gasSpinner.addChangeListener(e -> {
			amount = (int) ((JSpinner)e.getSource()).getValue();
		});

		gasPanel.setLayout(new BorderLayout());
		gasPanel.add(gasLabel, BorderLayout.PAGE_START);
		gasPanel.add(gasSpinner, BorderLayout.PAGE_END);

		frame.add(gasPanel);

		controlPanel.setLayout(new GridLayout(2, 4));

		controlPanel.add(gasButton, 0);
		controlPanel.add(turboOnButton, 1);
		controlPanel.add(brakeButton, 2);
		controlPanel.add(turboOffButton, 3);
		controlPanel.add(leftButton, 4);
		controlPanel.add(rightButton, 5);

		controlPanel.setPreferredSize(new Dimension(width/2 + 4, 200));

		frame.add(controlPanel);

		controlPanel.setBackground(Color.CYAN);

		startButton.setBackground(Color.blue);
		startButton.setForeground(Color.green);
		startButton.setPreferredSize(new Dimension(width/5 - 5, 200));

		frame.add(startButton);

		stopButton.setBackground(Color.red);
		stopButton.setForeground(Color.black);
		stopButton.setPreferredSize(new Dimension(width/5 - 5, 200));

		frame.add(stopButton);

		frame.pack();

		Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
		
		frame.setLocation(
			dim.width/2 - frame.getSize().width/2, 
			dim.height/2 - frame.getSize().height/2
		);

		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
}

