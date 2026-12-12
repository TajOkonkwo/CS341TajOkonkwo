package okonkwocornez;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Color;
import java.awt.Graphics;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.Timer;

import observations.*;

/**
 * The application body that contains each {@code GameObject} and draws them on the screen;
 * Acts as both an {@code Observer} to the {@code Controller} and a {@code Subject} to the {@code GameObjects}
 * @author Trish Cornez
 * @author Taj Okonkwo
 */
public class Canvas extends JComponent implements Subject, Observer, ActionListener {
	// DEFAULT SERIAL NUMBER
	private static final long serialVersionUID = 1L;

	private JFrame frame;
	private Timer gameLoopTimer;
	private List<GameObject> gameObjectList; // The only set of observers for the Canvas as a subject
	private int highlighted = 0;
	private HighlightRect rect;

	public Canvas() {
		// TASK 1: CREATE A LIST OF CHARACTERS THAT WILL APPEAR ON THE CANVAS
		gameObjectList = new LinkedList<GameObject>();

		// TASK 2: CREATE A WINDOW FOR THE APPLICATION
		frame = new JFrame("Animation Canvas");
		frame.setSize(800, 800);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.add(this);

		// TASK 3: CONSTRUCT A TIMER FOR GAME LOOP
		gameLoopTimer = new Timer(25, this);
		gameLoopTimer.start();

		setFocusTraversalKeysEnabled(false);

		// TASK 4: MAKE THE WINDOW VISIBLE
		frame.setVisible(true);

	}
	
	/**
	 * Adds GameObjects to the List, which are later added to the Canvas
	 */
	public synchronized void addGameObject(GameObject sprite) {
		gameObjectList.add(sprite);
	}

	/**
	 * Return the highlighted object
	 * @return
	 */
	public GameObject getHighlightedObject() {
		return gameObjectList.get(highlighted);
	}

	/**
	 * Return the list of game objects
	 * @return
	 */
	public List<GameObject> getGameObjects() {
		return gameObjectList;
	}
	
	/**
	 * Get the highlighted rectangle
	 * @return
	 */
	public HighlightRect getRect() {
		return rect;
	}

	/**
	 * 
	 * @param rect
	 */
	public void setRect(HighlightRect rect) {
		this.rect = rect;
	}

	// ****************************************************
	// Canvas must implement the inherited abstract method
	// ActionListener.actionPerformed(ActionEvent)
	
	/**
	 * Draws the GameObject graphic onto the Canvas
	 */
	public synchronized void paint(Graphics g) {
		// 1. Draw rectangle
		g.setColor(new Color(255, 0, 0)); // Red outline
		g.fillRect(rect.getX() - 5, rect.getY() - 5, rect.getWidth() + 10, rect.getHeight() + 10);
		g.setColor(new Color(255, 255, 255)); // White background
		g.fillRect(rect.getX(), rect.getY(), rect.getWidth(), rect.getHeight());
		
		// 2. Draw game objects
		for (GameObject s : gameObjectList) {
			s.draw(this, g);
		}
	}

	/**
	 * Perform game loop operations
	 */
	public synchronized void actionPerformed(ActionEvent e) {
		for (GameObject gameObject : gameObjectList) {
			moveGameObject(gameObject);
		}
		repaint();
	}

	@Override
	public void observe(ObservationEvent e) {
		if (e.getType() == "switchUserObject") {
			// If the Canvas is called to switch the user object, change the highlighted ID and 
			switchHighlightedObject();
		} else if (e.getType() == "startMoving") {
			// If the Canvas is called to start moving the user object, move the object
			HashMap<String, Object> args = (HashMap<String, Object>) e.getArgs().clone();
			args.put("gameObject", getHighlightedObject());
			send(new ObservationEvent("startMoving", args));
			
		} else if (e.getType() == "stopMoving") {
			// If the Canvas is called to stop moving the user object, stop moving the object
			HashMap<String, Object> args = (HashMap<String, Object>) e.getArgs().clone();
			args.put("gameObject", getHighlightedObject());
			send(new ObservationEvent("stopMoving", args));
		}
	}

	@Override
	public boolean isConnected(Subject s) {
		return s.isConnected(this);
	}

	@Override
	public void attach(Observer o) {
		throw new UnsupportedOperationException("Unable to attach new observers");
	}

	@Override
	public void detach(Observer o) {
		throw new UnsupportedOperationException("Unable to detach new observers");
	}

	@Override
	public void send(ObservationEvent e) {
		for (GameObject o: gameObjectList)
			o.observe(e);
	}

	@Override
	public boolean isConnected(Observer o) {
		return gameObjectList.contains(o);
	}

	@Override
	public List<Observer> getObservers() {
		throw new UnsupportedOperationException("Use getGameObjects() instead");
	}

	/**
	 * Move the {@code GameObject} according to game loop (independent of user action)
	 * @param gameObject
	 */
	private void moveGameObject(GameObject gameObject) {
		gameObject.move(this);
		gameObject.setImage();
	}

	/**
	 * Switch the highlighted {@code GameObject}
	 */
	private void switchHighlightedObject() {
		// 1. Increment the highlight value and evaluate mod gameObjectList.size()
		highlighted = (highlighted + 1) % gameObjectList.size();
		
		// 2. Set the rectangle to follow the new object
		rect.setGameObject(getHighlightedObject());
		
		// 3. Send an event to highlight the new object
		HashMap<String, Object> args = new HashMap<>();
		send(new ObservationEvent("becomeHighlighted", args));
		
		System.out.println("DEBUG: Changed highlighted object to " + highlighted);
	}

}
