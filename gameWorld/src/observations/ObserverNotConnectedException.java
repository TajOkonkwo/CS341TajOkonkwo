package observations;

public class ObserverNotConnectedException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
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
