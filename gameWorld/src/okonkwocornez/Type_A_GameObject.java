package okonkwocornez;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.LinkedList;
import javax.swing.Icon;
import javax.swing.ImageIcon;

import observations.*;

/**
 * A game object that moves up and down automatically, but can also be moved by the user in this manner when highlighted. The object will not move if it is blocked by the edge of the canvas.
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Taj Okonkwo
 * @version 1.0
 */
public class Type_A_GameObject extends GameObject {
	
	// Constructors

	/**
	 * Explicit constructor - Instantiate the game object with an {@code x} and a {@code y}
	 * @param x the x position
	 * @param y the y position
	 */
	public Type_A_GameObject(int x, int y) {
		super(x, y);
		setDirection(Direction.DOWN); // Move down at start

		imageList = new LinkedList<Icon>();
		imageList.add(new ImageIcon("images/Type_A_Up.png"));
		imageList.add(new ImageIcon("images/Type_A_Down.png"));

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
			case Direction.UP:
				setY(getY() - getVelocity());
				if (getY() < 0) {
					setY(0);
				}
				break;
			case Direction.DOWN:
				setY(getY() + getVelocity());
				if (getY() + iconHeight > canvasHeight) {
					setY((int) (canvasHeight - iconHeight));
				}
				break;
			default:
				break;
			}
		} else if (!isHighlighted()) {
			// Automatically move up and down, switching direction if edge is reached
			switch (getDirection()) {
			case Direction.NONE:
				setDirection(Direction.DOWN);
				// Do not break but continue switch with new direction
			case Direction.UP:
				setY(getY() - getVelocity());
				if (getY() < 0) {
					setDirection(Direction.DOWN);
					setY(0);
				}
				break;
			case Direction.DOWN:
				setY(getY() + getVelocity());
				if (getY() + iconHeight > canvasHeight) {
					setDirection(Direction.UP);
					setY((int) (canvasHeight - iconHeight));
				}
				break;
			default:
				break;
			}
		}
	}

	public void setImage() {
		switch (getDirection()) {
		case Direction.UP:
			currentImage = 0;
			break;
		case Direction.DOWN:
			currentImage = 1;
			break;
		}
	}

}
