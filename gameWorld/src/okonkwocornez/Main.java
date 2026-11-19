package okonkwocornez;

/**
 * @author Taj Okonkwo
 */
public class Main {

	public static void main(String[] args) {
		// 1. Instantiate canvas
		Canvas canvas = new Canvas();
		
		// 2. Add a game object
		Type_D_GameObject d = new Type_D_GameObject(0, 0);
		canvas.addGameObject(d);
	}

}
