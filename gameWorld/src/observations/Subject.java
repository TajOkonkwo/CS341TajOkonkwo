package observations;

import java.util.List;

/**
 * An object that sends {@code ObservationEvents}
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Taj Okonkwo
 * @version 1.0
 */
public interface Subject {

	/**
	 * Add an {@code Observer} to receive events
	 * @param o the {@code Observer} to attach
	 */
	public void attach(Observer o);
	
	/**
	 * Remove an {@code Observer} to prevent them from receiving events
	 * @param o the {@code Observer} to detach
	 * @throws ObserverNotConnectedException if {@code o} is not already attached to this {@code Subject}
	 */
	public void detach(Observer o);
	
	/**
	 * Send an {@code ObservationEvent} to all {@code Observers}
	 * @param e the {@code ObservationEvent} to be sent
	 */
	public void send(ObservationEvent e);
	
	/**
	 * Is an {@code Observer} {@code o} connected to this {@code Subject}?
	 * @param o the {@code Observer} whose status to check
	 * @return {@code true} if {@code o} is an {@code Observer} of this object
	 */
	public boolean isConnected(Observer o);
	
	/**
	 * Get the list of all {@code Observers}
	 * @return the list of all {@code Observers} as an abstract {@code List}
	 */
	public List<Observer> getObservers();
	
}
