package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import okonkwocornez.GameObject;
import okonkwocornez.Main;

class TestApp {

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
