package okonkwocornez;

import java.awt.EventQueue;

/**
 * @author Taj Okonkwo
 */
public class Main {
	
	private Canvas canvas;
	private Controller controller;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				Main main = new Main();
			}
		});
	}
	
	public Main() {
		init();
	}
	
	public void init() {
		// 1. Instantiate canvas and controller
		canvas = new Canvas();
		controller = new Controller(canvas);
		
		// 2. Add two game objects and a rectangle
		Type_D_GameObject d1 = new Type_D_GameObject(50, 50);
		Type_D_GameObject d2 = new Type_D_GameObject(300, 50);
		canvas.setRect(new HighlightRect(d1, 10));
		
		d1.setVelocity(10); // Set Velocity
		d2.setVelocity(10); // Set Velocity
		
		canvas.addGameObject(d1);
		canvas.addGameObject(d2);
		
		canvas.setFocusable(true);
	}

	/**
	 * Get the canvas
	 * @return
	 */
	public Canvas getCanvas() {
		return canvas;
	}

	/**
	 * Get the controller
	 * @return
	 */
	public Controller getController() {
		return controller;
	}

}
