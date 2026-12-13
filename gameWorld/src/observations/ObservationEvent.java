package observations;

import java.util.HashMap;

/**
 * An event to be observed by an {@code Observer}
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Taj Okonkwo
 * @version 1.0
 */
public class ObservationEvent {

	// Data Members
	
	private String type;
	private HashMap<String, Object> args;
	
	// Constructors
	
	/**
	 * Explicit constructor | Create an event with a {@code type} but with no arguments
	 * @param type the observation type; This is used as a unique identifier for all {@code ObservationEvents}
	 */
	public ObservationEvent(String type) {
		super();
		this.type = type;
		this.args = new HashMap<>();
	}
	
	/**
	 * Explicit constructor | Create an event with a {@code type} and a set of arguments {@code args}
	 * @param type the observation type; This is used as a unique identifier for all {@code ObservationEvents}
	 * @param args arguments to be passed into the event (key - name; value - arg value)
	 */
	public ObservationEvent(String type, HashMap<String, Object> args) {
		super();
		this.type = type;
		this.args = args;
	}

	// Getters & Setters
	
	/**
	 * Get the event type
	 * @return the event type
	 */
	public String getType() {
		return type;
	}
	
	/**
	 * Get the argument set
	 * @return the mapping of labels to arguments
	 */
	public HashMap<String, Object> getArgs() {
		return args;
	}
	
}
