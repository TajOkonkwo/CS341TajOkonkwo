package observations;

import java.util.HashMap;

/**
 * An event to be observed by an {@code Observer}
 * 
 * @author Taj Okonkwo
 */
public class ObservationEvent {

	private String type;
	private HashMap<String, Object> args;
	
	/**
	 * Explicit constructor | Create an event with a {@code type} but with no arguments
	 * @param type
	 * @param args
	 */
	public ObservationEvent(String type) {
		super();
		this.type = type;
		this.args = new HashMap<>();
	}
	
	/**
	 * Explicit constructor | Create an event with a {@code type} and a set of arguments {@code args}
	 * @param type
	 * @param args
	 */
	public ObservationEvent(String type, HashMap<String, Object> args) {
		super();
		this.type = type;
		this.args = args;
	}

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
