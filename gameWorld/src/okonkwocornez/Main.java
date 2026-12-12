package okonkwocornez;

import java.awt.EventQueue;

/**
 * @author Taj Okonkwo
 */
public class Main {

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
		// 1. Instantiate canvas
		Canvas canvas = new Canvas();
		
		// 2. Add a game object
		Type_D_GameObject d = new Type_D_GameObject(0, 0);
		d.setVelocity(10); // Set Velocity
		canvas.addGameObject(d);
		canvas.setFocusable(true);
		canvas.addKeyListener(d);
	}

}
