package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import okonkwocornez.GameObject;
import okonkwocornez.Main;

/**
 * JUnit test case for the application
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Taj Okonkwo
 * @version 1.0
 */
class TestApp {

	/**
	 * Test that the canvas and controller are connected, and that all game objects are connected to the canvas
	 */
	@Test
	void testRun() {
		// 1. Instantiate application
		Main m = new Main();
		
		// 2. Assert that canvas and controller are connected
		assertTrue(m.getController().isConnected(m.getCanvas()), "Canvas not connected to controller");
		
		// 3. Assert that all game objects are connected
		for (GameObject o: m.getCanvas().getGameObjects()) {
			assertTrue(o.isConnected(m.getCanvas()), "Game object not connected to canvas");
		}
	}

}
