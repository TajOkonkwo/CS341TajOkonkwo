package okonkwocornez;

import java.awt.EventQueue;

/**
 * The main class of the program; Instantiates the canvas and controller, adds game objects, and sets the highlight rectangle
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Taj Okonkwo
 * @version 1.0
 */
public class Main {
	
	// Data Members
	
	private Canvas canvas;
	private Controller controller;
	
	// Main and Constructor

	/**
	 * The main method | Instantiate the main class and run the program
	 * @param args the command line arguments
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				Main main = new Main();
			}
		});
	}
	
	/**
	 * Default constructor | Instantiate the main class and run the program
	 */
	public Main() {
		init();
	}
	
	// Methods
	
	/**
	 * Initialize the canvas and controller, add game objects, and set the highlight rectangle
	 */
	public void init() {
		// 1. Instantiate canvas and controller
		canvas = new Canvas();
		controller = new Controller(canvas);
		
		// 2. Add two game objects and a rectangle
		Type_A_GameObject a = new Type_A_GameObject(300, 50);
		Type_B_GameObject b = new Type_B_GameObject(300, 300);
		Type_C_GameObject c = new Type_C_GameObject(600, 50);
		Type_D_GameObject d = new Type_D_GameObject(50, 50);
		canvas.setRect(new HighlightRect(d, 10));
		
		a.setVelocity(10); // Set Velocity
		b.setVelocity(10); // Set Velocity
		c.setVelocity(10); // Set Velocity
		d.setVelocity(10); // Set Velocity
		
		canvas.addGameObject(d);
		canvas.addGameObject(a);
		canvas.addGameObject(b);
		canvas.addGameObject(c);
		
		canvas.setFocusable(true);
	}
	
	// Getters & Setters

	/**
	 * Get the canvas
	 * @return the {@code Canvas}
	 */
	public Canvas getCanvas() {
		return canvas;
	}

	/**
	 * Get the controller
	 * @return the {@code Controller}
	 */
	public Controller getController() {
		return controller;
	}

}
