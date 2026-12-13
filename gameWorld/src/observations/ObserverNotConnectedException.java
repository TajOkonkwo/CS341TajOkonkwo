package observations;

/**
 * Thrown if trying to operate with an {@code Observer} which is disconnected from a calling {@code Subject}
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Taj Okonkwo
 * @version 1.0
 */
public class ObserverNotConnectedException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	// Constructors
	
	/**
	 * Explicit constructor | create exception with a message
	 * @param msg
	 */
	public ObserverNotConnectedException(String msg) {
		super(msg);
	}
	
	/**
	 * Default constructor | create exception with default message
	 */
	public ObserverNotConnectedException() {
		super("The requested observer is not connected to the subject.");
	}

}
