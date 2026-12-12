package observations;

/**
 * An object that receives {@code ObservationEvents}
 * 
 * @author Taj Okonkwo
 */
public interface Observer {

	/**
	 * Receive an {@code ObservationEvent} and update the state of the object accordingly
	 * @param e
	 */
	public void observe(ObservationEvent e);
	
	/**
	 * Is this {@code Observer} connected to a {@code Subject} {@code s}?
	 * @param s
	 * @return 
	 */
	public boolean isConnected(Subject s);
	
}
