package okonkwocornez;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import observations.*;

/**
 * Manages all user input; serves as a {@code Subject} to a {@code Canvas}
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Taj Okonkwo
 * @version 1.0
 */
public class Controller implements Subject, ActionListener, KeyListener {
	
	// Data Members
	
	private Canvas canvasObserver; // The only observer for the controller
	
	// Constructors
	
	/**
	 * Explicit constructor | create the controller with a {@code Canvas} as its observer
	 * @param canvasObserver
	 */
	public Controller(Canvas canvasObserver) {
		attach(canvasObserver);
	}
	
	// Implemented Methods

	@Override
	public void attach(Observer o) {
		if (canvasObserver != null || !(o instanceof Canvas))
			throw new UnsupportedOperationException("Not allowed to change the observer");
		canvasObserver = (Canvas) o;
		canvasObserver.addKeyListener(this);
	}

	@Override
	public void detach(Observer o) {
		throw new UnsupportedOperationException("Not allowed to detach the observer");
	}

	@Override
	public void send(ObservationEvent e) {
		canvasObserver.observe(e);
	}

	@Override
	public boolean isConnected(Observer o) {
		return true;
	}

	@Override
	public List<Observer> getObservers() {
		List<Observer> observers = new ArrayList<>();
		observers.add(canvasObserver);
		return observers;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyTyped(KeyEvent e) {
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		// If an arrow key is pressed, send an observation event to move the user object
		int direction = -1;
		String observationType = "startMoving";
		
		switch (e.getKeyCode()) {
		case KeyEvent.VK_LEFT: direction = Direction.LEFT; break;
		case KeyEvent.VK_KP_LEFT: direction = Direction.LEFT; break;
		case KeyEvent.VK_A: direction = Direction.LEFT; break;
		
		case KeyEvent.VK_UP: direction = Direction.UP; break;
		case KeyEvent.VK_KP_UP: direction = Direction.UP; break;
		case KeyEvent.VK_W: direction = Direction.UP; break;
		
		case KeyEvent.VK_DOWN: direction = Direction.DOWN; break;
		case KeyEvent.VK_KP_DOWN: direction = Direction.DOWN; break;
		case KeyEvent.VK_S: direction = Direction.DOWN; break;
		
		case KeyEvent.VK_RIGHT: direction = Direction.RIGHT; break;
		case KeyEvent.VK_KP_RIGHT: direction = Direction.RIGHT; break;
		case KeyEvent.VK_D: direction = Direction.RIGHT; break;
		default: observationType = ""; break;
		}
		
		if (observationType.equals("startMoving")) {
			HashMap<String, Object> args = new HashMap<>();
			args.put("key", direction);
			System.out.println("DEBUG: Start moving object");
			send(new ObservationEvent("startMoving", args));
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// If TAB is selected, send an observation event to switch the user-controlled object
		if (e.getKeyCode() == KeyEvent.VK_TAB) {
			send(new ObservationEvent("switchUserObject"));
		} else {
			// If an arrow key is pressed, send an observation event to stop moving the user object
			String observationType = "startMoving";
			
			switch (e.getKeyCode()) {
			case KeyEvent.VK_LEFT: break;
			case KeyEvent.VK_KP_LEFT: break;
			case KeyEvent.VK_A: break;
			
			case KeyEvent.VK_UP: break;
			case KeyEvent.VK_KP_UP: break;
			case KeyEvent.VK_W: break;
			
			case KeyEvent.VK_DOWN: break;
			case KeyEvent.VK_KP_DOWN: break;
			case KeyEvent.VK_S: break;
			
			case KeyEvent.VK_RIGHT: break;
			case KeyEvent.VK_KP_RIGHT: break;
			case KeyEvent.VK_D: break;
			default: observationType = ""; break;
			}
			
			if (observationType.equals("startMoving")) {
				System.out.println("DEBUG: Stop moving object");
				send(new ObservationEvent("stopMoving"));
			}
		}
	}

}
