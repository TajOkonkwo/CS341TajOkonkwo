package okonkwocornez;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.LinkedList;
import javax.swing.Icon;
import javax.swing.ImageIcon;

import observations.*;

/**
 * A game object that moves counter-clockwise automatically, but can also be moved by the user in this manner when highlighted. The object will not move if it is blocked by the edge of the canvas.
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Taj Okonkwo
 * @version 1.0
 */
public class Type_B_GameObject extends GameObject {

	// Data Members
	
	private boolean blocked; // Has the USER reached the edge of the screen when moving?
	
	// Constructors
	
	/**
	 * Explicit constructor - Instantiate the game object with an {@code x} and a {@code y}
	 * @param x
	 * @param y
	 */
	public Type_B_GameObject(int x, int y) {
		super(x, y);
		setDirection(Direction.DOWN); // Move down at start

		imageList = new LinkedList<Icon>();
		imageList.add(new ImageIcon("images/Type_B_Up.png"));
		imageList.add(new ImageIcon("images/Type_B_Left.png"));
		imageList.add(new ImageIcon("images/Type_B_Down.png"));
		imageList.add(new ImageIcon("images/Type_B_Right.png"));

	}
	
	// Implemented Methods
	
	public void observe(ObservationEvent e) {
		// 1. New condition: Only move if the requested direction is already the current direction
		if (e.getType().equals("startMoving") && ((int) e.getArgs().get("key")) != getDirection())
			return;
		
		// 2. Call the super method
		super.observe(e);
		
		// 3. Perform specific updates from observation
		if (e.getType().equals("startMoving") && e.getArgs().get("gameObject") == this) {
			// Change movement based on specific arrow
			blocked = false;
			setDirection((int) e.getArgs().get("key"));
		}
	}

	public void move(Canvas c) {
		// 1. Do not move if blocked
		if (blocked)
			return;
		
		// 2. Set image
		Icon icon = getCurrentImage();

		int iconHeight = icon.getIconHeight();
		int iconWidth = icon.getIconWidth();
		int canvasHeight = (int) c.getSize().getHeight();
		int canvasWidth = (int) c.getSize().getWidth();
		
		// 3. Perform movement
		if (isMovingByUser()) {
			// Move with user input
			switch (getDirection()) {
			case Direction.UP:
				setY(getY() - getVelocity());
				if (getY() < 0) {
					setY(0); // Start moving left when edge is reached
					setDirection(Direction.LEFT);
					blocked = true;
				}
				break;
			case Direction.LEFT:
				setX(getX() - getVelocity());
				if (getX() < 0) {
					setX(0); // Start moving down when edge is reached
					setDirection(Direction.DOWN);
					blocked = true;
				}
				break;
			case Direction.DOWN:
				setY(getY() + getVelocity());
				if (getY() + iconHeight > canvasHeight) {
					setY((int) (canvasHeight - iconHeight)); // Start moving right when edge is reached
					setDirection(Direction.RIGHT);
					blocked = true;
				}
				break;
			case Direction.RIGHT:
				setX(getX() + getVelocity());
				if (getX() + iconWidth > canvasWidth) {
					setX((int) (canvasWidth - iconWidth)); // Start moving up when edge is reached
					setDirection(Direction.UP);
					blocked = true;
				}
				break;
			default:
				break;
			}
		} else if (!isHighlighted()) {
			// Automatically cycle counterclockwise, switching direction if edge is reached
			switch (getDirection()) {
			case Direction.UP:
				setY(getY() - getVelocity());
				if (getY() < 0) {
					setY(0);
					setDirection(Direction.LEFT);
				} else break;
			case Direction.LEFT:
				setX(getX() - getVelocity());
				if (getX() < 0) {
					setX(0);
					setDirection(Direction.DOWN);
				} else break;
			case Direction.DOWN:
				setY(getY() + getVelocity());
				if (getY() + iconHeight > canvasHeight) {
					setY((int) (canvasHeight - iconHeight));
					setDirection(Direction.RIGHT);
				} else break;
			case Direction.RIGHT:
				setX(getX() + getVelocity());
				if (getX() + iconWidth > canvasWidth) {
					setX((int) (canvasWidth - iconWidth));
					setDirection(Direction.UP);
				} 
				break;
			default:
				break;
			}
		}
	}

	/** 
	 * Specify the image to display
	 */ 
	public void setImage() {
		if (blocked) // Do not reset the image if blocked
			return;
		
		switch (getDirection()) {
		case Direction.UP:
			currentImage = 0;
			break;
		case Direction.RIGHT:
			currentImage = 1;
			break;
		case Direction.DOWN:
			currentImage = 2;
			break;
		case Direction.LEFT:
			currentImage = 3;
			break;
		}
	}

}
