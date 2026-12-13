package observations;

/**
 * An object that receives (observes) {@code ObservationEvents}
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Taj Okonkwo
 * @version 1.0
 */
public interface Observer {

	/**
	 * Receive an {@code ObservationEvent} and update the state of the object accordingly
	 * @param e the {@code ObservationEvent} observed
	 */
	public void observe(ObservationEvent e);
	
	/**
	 * Is this {@code Observer} connected to a {@code Subject} {@code s}?
	 * @param s the {@code Subject} whose status to check
	 * @return {@code true} if this {@code Observer} is observing {@code s}
	 */
	public boolean isConnected(Subject s);
	
}
