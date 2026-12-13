package okonkwocornez;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Rectangle;
import javax.swing.JComponent;

/**
 * The red rectangle surrounding the highlighted object;
 * The rectangle does not have independent x and y values or width/height. Instead, those are determined by the associated {@code GameObject} and a specified buffer size.
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Taj Okonkwo
 * @version 1.0
 */
public class HighlightRect {
	
	// Data Members
	
	private GameObject gameObject;
	private int buffer;
	
	// Constructors
	
	/**
	 * Explicit constructor | Create a rectangle around a {@code gameObject} with a buffer size {@code buffer}
	 * @param gameObject the associated {@code GameObject}
	 * @param buffer the buffer size
	 */
	public HighlightRect(GameObject gameObject, int buffer) {
		super();
		this.gameObject = gameObject;
		this.buffer = buffer;
	}
	
	// Getters & Setters

	/**
	 * Get the width of this rectangle as determined by the buffer and associated {@code GameObject}
	 * @return the width
	 */
	public int getWidth() {
		return gameObject.imageList.get(0).getIconWidth() + 2 * buffer; // Uses width for both to make the object a square
	}

	/**
	 * Get the height of this rectangle as determined by the buffer and associated {@code GameObject}
	 * @return the height
	 */
	public int getHeight() {
		return gameObject.imageList.get(0).getIconWidth() + 2 * buffer; // Uses width for both to make the object a square
	}

	/**
	 * Get the x position of this rectangle as determined by the buffer and associated {@code GameObject}
	 * @return the x position
	 */
	public int getX() {
		return gameObject.getX() - buffer;
	}

	/**
	 * Get the y position of this rectangle as determined by the buffer and associated {@code GameObject}
	 * @return the y position
	 */
	public int getY() {
		return gameObject.getY() - buffer;
	}

	/**
	 * Get the associated {@code GameObject}
	 * @return the {@code GameObject}
	 */
	public GameObject getGameObject() {
		return gameObject;
	}

	/**
	 * Set the associated {@code GameObject}
	 * @param gameObject the {@code GameObject}
	 */
	public void setGameObject(GameObject gameObject) {
		this.gameObject = gameObject;
	}

}
