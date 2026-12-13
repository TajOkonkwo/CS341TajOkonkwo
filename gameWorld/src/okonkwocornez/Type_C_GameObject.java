package okonkwocornez;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.LinkedList;
import javax.swing.Icon;
import javax.swing.ImageIcon;

import observations.*;

/**
 * A game object that moves left and right automatically, but can also be moved by the user in this manner when highlighted. The object will not move if it is blocked by the edge of the canvas.
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Taj Okonkwo
 * @version 1.0
 */
public class Type_C_GameObject extends GameObject {

	// Constructors
	
	/**
	 * Explicit constructor - Instantiate the game object with an {@code x} and a {@code y}
	 * @param x
	 * @param y
	 */
	public Type_C_GameObject(int x, int y) {
		super(x, y);
		setDirection(Direction.LEFT); // Move left at start

		imageList = new LinkedList<Icon>();
		imageList.add(new ImageIcon("images/Type_C_Left.png"));
		imageList.add(new ImageIcon("images/Type_C_Right.png"));

	}
	
	// Implemented Methods
	
	public void observe(ObservationEvent e) {
		// 1. Call the super method
		super.observe(e);
		
		// 2. Change movement based on specific arrow
		if (e.getType().equals("startMoving") && e.getArgs().get("gameObject") == this)
			setDirection((int) e.getArgs().get("key"));
	}

	public void move(Canvas c) {
		Icon icon = getCurrentImage();

		int iconHeight = icon.getIconHeight();
		int iconWidth = icon.getIconWidth();
		int canvasHeight = (int) c.getSize().getHeight();
		int canvasWidth = (int) c.getSize().getWidth();
		
		if (isMovingByUser()) {
			// Move with user input
			switch (getDirection()) {
			case Direction.LEFT:
				setX(getX() - getVelocity());
				if (getX() < 0) {
					setX(0);
				}
				break;
			case Direction.RIGHT:
				setX(getX() + getVelocity());
				if (getX() + iconWidth > canvasWidth) {
					setX((int) (canvasWidth - iconWidth));
				}
				break;
			default:
				break;
			}
		} else if (!isHighlighted()) {
			// Automatically move left and right, switching direction if edge is reached
			switch (getDirection()) {
			case Direction.NONE:
				setDirection(Direction.LEFT);
				// Do not break but continue switch with new direction
			case Direction.LEFT:
				setX(getX() - getVelocity());
				if (getX() < 0) {
					setX(0);
					setDirection(Direction.RIGHT);
				}
				break;
			case Direction.RIGHT:
				setX(getX() + getVelocity());
				if (getX() + iconWidth > canvasWidth) {
					setX((int) (canvasWidth - iconWidth));
					setDirection(Direction.LEFT);
				}
				break;
			default:
				break;
			}
		}
	}

	public void setImage() {
		switch (getDirection()) {
		case Direction.RIGHT:
			currentImage = 0;
			break;
		case Direction.LEFT:
			currentImage = 1;
			break;
		}
	}

}
