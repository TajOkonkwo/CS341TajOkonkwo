package okonkwocornez;
import java.awt.Component;
import java.awt.Graphics;
import java.util.List;
import javax.swing.Icon;

import observations.*;

/**
 * A game object that can be drawn on the screen and moved across a {@code Canvas}
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Trish Cornez
 * @author Taj Okonkwo
 * @version 1.0
 */
public abstract class GameObject implements Observer {
	//EACH GAME OBJECT HAS AN X,Y LOCATION, VELOCITY, AND A DIRECTION

	// Data Members
	
	private int x;
	private int y;
	private int velocity;
	private int direction;
	
	private boolean isHighlighted;
	private boolean isMovingByUser;

	//EACH GAME OBJECT CAN HAVE A COLLECTION OF IMAGES
	protected List<Icon> imageList;
	protected int currentImage; 

	// Constructors
	
	/**
	 * Explicit constructor | Instantiate the game object with an {@code x} and a {@code y}
	 * @param x the x position
	 * @param y the y position
	 */
	public GameObject(int x, int y) {
		this.x = x;
		this.y = y;
		velocity = 0;
		currentImage = 0;
	}

	/**
	 * Draw the object on the screen
	 * @param c The Swing component
	 * @param g The graphics of the object
	 */
	public void draw(Component c, Graphics g) {
		imageList.get(currentImage).paintIcon(c, g, x, y);
	}

	// Implemented Methods
	
	public void observe(ObservationEvent e) {
		if (e.getType() == "becomeHighlighted" && e.getArgs().get("gameObject") == this) {
			isHighlighted = true;
			isMovingByUser = false;
			if (!(this instanceof Type_B_GameObject))
				direction = Direction.NONE;
		} else if (e.getType() == "becomeDeHighlighted" && e.getArgs().get("gameObject") == this) {
			isHighlighted = false;
			isMovingByUser = false;
			if (!(this instanceof Type_B_GameObject))
				direction = Direction.NONE;
		} else if (e.getType() == "startMoving" && e.getArgs().get("gameObject") == this)
			isMovingByUser = true;
		else if (e.getType() == "stopMoving" && e.getArgs().get("gameObject") == this) {
			isMovingByUser = false;
			if (!(this instanceof Type_B_GameObject))
				direction = Direction.NONE;
		}
	}
	
	public boolean isConnected(Subject s) {
		return s.isConnected(this);
	}

	// Abstract Methods
	
	/**
	 * Move across Canvas {@code c}
	 * @param c the {@code Canvas} to move across
	 */
	public abstract void move(Canvas c);

	
	/**
	 * Update the image
	 */
	public abstract void setImage();

	// Getters & Setters

	/**
	 * Get the x position of the game object
	 * @return the x position
	 */
	public int getX() {
		return x;
	}

	/**
	 * Set the x position of the game object
	 * @param x the x position
	 */
	public void setX(int x) {
		this.x = x;
	}

	/**
	 * Get the y position of the game object
	 * @return the y position
	 */
	public int getY() {
		return y;
	}

	/**
	 * Set the y position of the game object
	 * @param y
	 */
	public void setY(int y) {
		this.y = y;
	}

	/**
	 * Get the velocity of the game object
	 * @return the velocity
	 */
	public int getVelocity() {
		return velocity;
	}

	/**
	 * Set the velocity of the game object
	 * @param velocity the velocity
	 */
	public void setVelocity(int velocity) {
		this.velocity = velocity;
	}

	/**
	 * Get the direction of the game object
	 * @return the direction
	 */
	public int getDirection() {
		return direction;
	}

	/**
	 * Set the direction of the game object
	 * @param direction the direction
	 */
	public void setDirection(int direction) {
		this.direction = direction;
	}

	/**
	 * Get the current image of the game object
	 * @return the current image
	 */
	public Icon getCurrentImage() {
		return imageList.get(currentImage);
	}
	
	/**
	 * Is the game object highlighted?
	 * @return {@code true} if highlighted
	 */
	public boolean isHighlighted() {
		return isHighlighted;
	}

	/**
	 * Set the highlighted state of the game object
	 * @param isHighlighted {@code true} if highlighted
	 */
	public void setHighlighted(boolean isHighlighted) {
		this.isHighlighted = isHighlighted;
	}

	/**
	 * Is the game object moving by user?
	 * @return {@code true} if moving by user
	 */
	public boolean isMovingByUser() {
		return isMovingByUser;
	}

	/**
	 * Set the moving state of the game object
	 * @param isMoving {@code true} if moving by user
	 */
	public void setMovingByUser(boolean isMoving) {
		this.isMovingByUser = isMoving;
	}

}
