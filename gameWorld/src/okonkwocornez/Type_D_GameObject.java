package okonkwocornez;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.LinkedList;
import javax.swing.Icon;
import javax.swing.ImageIcon;

import observations.*;

/**
 * A game object that is stationary when inactive, but can be moved by the user in any direction when highlighted. The object will not move if it is blocked by the edge of the canvas.
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Taj Okonkwo
 * @version 1.0
 */
public class Type_D_GameObject extends GameObject {
	
	// Constructors

	/**
	 * Explicit constructor - Instantiate the game object with an {@code x} and a {@code y}
	 * @param x
	 * @param y
	 */
	public Type_D_GameObject(int x, int y) {
		super(x, y);
		setDirection(Direction.NONE);

		imageList = new LinkedList<Icon>();
		imageList.add(new ImageIcon("images/Type_D_Up.png"));
		imageList.add(new ImageIcon("images/Type_D_Down.png"));
		imageList.add(new ImageIcon("images/Type_D_Left.png"));
		imageList.add(new ImageIcon("images/Type_D_Right.png"));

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
		if (isMovingByUser()) {
			Icon icon = getCurrentImage();

			int iconHeight = icon.getIconHeight();
			int iconWidth = icon.getIconWidth();
			int canvasHeight = (int) c.getSize().getHeight();
			int canvasWidth = (int) c.getSize().getWidth();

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
		}
	}

	/** SPECIFY THE IMAGE TO DISPLAY
	 * USED FOR ANIMATION
	 */ 
	public void setImage() {
		if (isMovingByUser()) {
			switch (getDirection()) {
			case Direction.NONE:
				break;
			case Direction.UP:
				currentImage = 0;
				break;
			case Direction.DOWN:
				currentImage = 1;
				break;
			case Direction.RIGHT:
				currentImage = 2;
				break;
			case Direction.LEFT:
				currentImage = 3;
				break;
			}
		}
	}

}
