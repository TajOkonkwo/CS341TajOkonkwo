package okonkwocornez;
import java.awt.Component;
import java.awt.Graphics;
import java.util.List;
import javax.swing.Icon;

import observations.*;

public abstract class GameObject implements Observer {
	//EACH GAME OBJECT HAS AN X,Y LOCATION, VELOCITY, AND A DIRECTION

	private int x;
	private int y;
	private int velocity;
	private int direction;
	
	private boolean isHighlighted;
	private boolean isMoving;

	//EACH GAME OBJECT CAN HAVE A COLLECTION OF IMAGES
	protected List<Icon> imageList;
	protected int currentImage; 

	/**
	 * Explicit constructor | Instantiate the game object with an {@code x} and a {@code y}
	 * @param x
	 * @param y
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

	//IMPLEMENTED METHODS
	public void observe(ObservationEvent e) {
		if (e.getType() == "becomeHighlighted" && e.getArgs().get("gameObject") == this)
			isHighlighted = true;
		else if (e.getType() == "startMoving" && e.getArgs().get("gameObject") == this)
			isMoving = true;
		else if (e.getType() == "stopMoving" && e.getArgs().get("gameObject") == this) {
			isMoving = false;
			direction = Direction.NONE;
		}
	}
	
	public boolean isConnected(Subject s) {
		return s.isConnected(this);
	}

	//ABSTRACT METHODS
	/**
	 * Move across Canvas {@code c}
	 * @param c
	 */
	public abstract void move(Canvas c);

	
	/**
	 * Update the image
	 */
	public abstract void setImage();

	// SETTERS AND GETTERS

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public void setVelocity(int velocity) {
		this.velocity = velocity;
	}

	public int getVelocity() {
		return velocity;
	}

	public int getDirection() {
		return direction;
	}

	public void setDirection(int direction) {
		this.direction = direction;
	}

	public Icon getCurrentImage() {
		return imageList.get(currentImage);
	}
	
	public boolean isHighlighted() {
		return isHighlighted;
	}

	public void setHighlighted(boolean isHighlighted) {
		this.isHighlighted = isHighlighted;
	}

	public boolean isMoving() {
		return isMoving;
	}

	public void setMoving(boolean isMoving) {
		this.isMoving = isMoving;
	}

}
