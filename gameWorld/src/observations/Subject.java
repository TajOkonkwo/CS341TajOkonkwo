package observations;

import java.util.List;

/**
 * An object that sends {@code ObservationEvents}
 * 
 * @author Taj Okonkwo
 */
public interface Subject {

	/**
	 * Add an {@code Observer} to receive events
	 * @param o
	 */
	public void attach(Observer o);
	
	/**
	 * Remove an {@code Observer} to prevent them from receiving events
	 * @param o
	 */
	public void detach(Observer o);
	
	/**
	 * Send an {@code ObservationEvent} to all {@code Observers}
	 * @param e
	 */
	public void send(ObservationEvent e);
	
	/**
	 * Is an {@code Observer} {@code o} connected to this {@code Subject}?
	 * @param o
	 * @return
	 */
	public boolean isConnected(Observer o);
	
	/**
	 * Get the list of all {@code Observers}
	 * @return
	 */
	public List<Observer> getObservers();
	
}
