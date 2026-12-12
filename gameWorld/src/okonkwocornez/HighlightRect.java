package okonkwocornez;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Rectangle;
import javax.swing.JComponent;

/**
 * The red rectangle surrounding the highlighted object;
 * The rectangle does not have independent x and y values or width/height. Instead, those are determined by the associated {@code GameObject} and a specified buffer size.
 * 
 * @author Taj Okonkwo
 */
public class HighlightRect {
	
	private GameObject gameObject;
	private int buffer;
	
	/**
	 * Explicit constructor | Create a rectangle around a {@code gameObject} with a buffer size {@code buffer}
	 * @param gameObject
	 * @param buffer
	 */
	public HighlightRect(GameObject gameObject, int buffer) {
		super();
		this.gameObject = gameObject;
		this.buffer = buffer;
	}

	/**
	 * Get the width of this rectangle as determined by the buffer and associated {@code GameObject}
	 * @return
	 */
	public int getWidth() {
		return gameObject.getCurrentImage().getIconWidth() + 2 * buffer;
	}

	/**
	 * Get the height of this rectangle as determined by the buffer and associated {@code GameObject}
	 * @return
	 */
	public int getHeight() {
		return gameObject.getCurrentImage().getIconHeight() + 2 * buffer;
	}

	/**
	 * Get the x position of this rectangle as determined by the buffer and associated {@code GameObject}
	 * @return
	 */
	public int getX() {
		return gameObject.getX() - buffer;
	}

	/**
	 * Get the y position of this rectangle as determined by the buffer and associated {@code GameObject}
	 * @return
	 */
	public int getY() {
		return gameObject.getY() - buffer;
	}

	/**
	 * Get the associated {@code GameObject}
	 * @return
	 */
	public GameObject getGameObject() {
		return gameObject;
	}

	/**
	 * Set the associated {@code GameObject}
	 * @param gameObject
	 */
	public void setGameObject(GameObject gameObject) {
		this.gameObject = gameObject;
	}

}
