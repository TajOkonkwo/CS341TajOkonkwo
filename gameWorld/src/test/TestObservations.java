package test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.junit.jupiter.api.Test;

import observations.*;

/**
 * JUnit test case to test all classes in the {@code observations} package and demonstrate observer design pattern
 * <p>Comments, documentation, and code generated in part by GitHub Copilot</p>
 * 
 * @author Taj Okonkwo
 * @version 1.0
 */
class TestObservations {

	/**
	 * Test observer and subject attachment and how it interacts with sending and receiving events
	 */
	@Test
	void testAttach() {
		// 1. Declare a subject
		TestSubject s = new TestSubject();
		
		// 2. Assert that no observers are attached
		assertTrue(s.getObservers().isEmpty(), "Subject observers are not empty on instantiation");
		
		// 3. Declare two observers: one attached and one not attached
		TestObserver o1 = new TestObserver();
		s.attach(o1);
		
		TestObserver o2 = new TestObserver();
		
		// 4. Assert that o1 is attached and o2 is not
		assertTrue(s.isConnected(o1), "Observer called to be connected is not registered as connected by subject");
		assertFalse(s.isConnected(o2), "Observer not called to be connected is registered as connected by subject");
		
		// 5. Send an event and collect the arguments
		HashMap<String, Object> myArgs = new HashMap<>();
		myArgs.put("testArg", 1);
		s.send(new ObservationEvent("test", myArgs));
		
		HashMap<Observer, Object> argsCollected = new HashMap<>();
		argsCollected.put(o1, o1.observedArgs);
		argsCollected.put(o2, o2.observedArgs);
		
		// 6. Assert that only the attached observers received the event
		assertFalse(((ArrayList<Object>)argsCollected.get(o1)).isEmpty(), "Connected observer lacks collected arguments");
		assertTrue(((ArrayList<Object>)argsCollected.get(o2)).isEmpty(), "Unconnected observer contains collected arguments");
	}
	
	/**
	 * Test observer and subject detachment and how it interacts with sending and receiving events
	 */
	@Test
	void testDetach() {
		// 1. Declare a subject
		TestSubject s = new TestSubject();
		
		// 2. Create an observer and attach to subject
		TestObserver o = new TestObserver();
		assertThrows(ObserverNotConnectedException.class, () -> {
			s.detach(o);
		}, "Never-attached observer allowed to be detached");
		s.attach(o);
		
		// 3. Send an event and collect the arguments
		HashMap<String, Object> myArgs1 = new HashMap<>();
		myArgs1.put("test1", 1);
		s.send(new ObservationEvent("test", myArgs1));
		
		ArrayList<Object> argsCollected1 = new ArrayList<>();
		argsCollected1.addAll(o.getObservedArgs());
		o.resetObservedArgs();
		
		// 4. Detach the observer and assert the loss of connection
		s.detach(o);
		assertFalse(s.isConnected(o), "Observer registered as connected by subject after called disconnection");
		assertFalse(o.isConnected(s), "Subject registered as connected by observer after called disconnection");
		assertThrows(ObserverNotConnectedException.class, () -> {
			s.detach(o);
		}, "Already-detached observer allowed to be detached");
		
		// 5. Send another signal and collect the arguments
		HashMap<String, Object> myArgs2 = new HashMap<>();
		myArgs2.put("test2", 2);
		s.send(new ObservationEvent("test", myArgs2));
		
		ArrayList<Object> argsCollected2 = new ArrayList<>();
		argsCollected2.addAll(o.getObservedArgs());
		
		// 6. Assert that only the first arguments were collected
		assertFalse(argsCollected2.contains(1), "New collected arguments contains an old argument");
	}
	
	/**
	 * An implemented {@code Subject} for testing purposes
	 */
	private static class TestSubject implements Subject {
		
		// Data Members
		
		private ArrayList<Observer> observers;
		
		// Constructors
		
		/**
		 * Default constructor | create test subject
		 */
		public TestSubject() {
			observers = new ArrayList<>();
		}
		
		// Implemented Methods

		@Override
		public void attach(Observer o) {
			observers.add(o);
		}

		@Override
		public void detach(Observer o) {
			if (!observers.contains(o))
				throw new ObserverNotConnectedException();
			observers.remove(o);
		}

		@Override
		public void send(ObservationEvent e) {
			for (Observer o: observers)
				o.observe(e);
		}

		@Override
		public boolean isConnected(Observer o) {
			return observers.contains(o);
		}

		@Override
		public List<Observer> getObservers() {
			return observers;
		}
		
	}
	
	/**
	 * An implemented {@code Observer} for testing purposes
	 */
	private static class TestObserver implements Observer {
		
		// Data Members
		
		private ArrayList<String> observedEvents;
		private ArrayList<Object> observedArgs;
		
		// Constructors
		
		/**
		 * Default constructor | create test observer
		 */
		public TestObserver() {
			observedEvents = new ArrayList<>();
			observedArgs = new ArrayList<>();
		}
		
		// Implemented Methods

		@Override
		public void observe(ObservationEvent e) {
			observedEvents.add(e.getType());
			observedArgs.addAll(e.getArgs().values());
		}
		
		@Override
		public boolean isConnected(Subject s) {
			return s.isConnected(this);
		}

		// Getters and Setters

		/**
		 * Get the list of observed events
		 * @return the list of observed events
		 */
		public ArrayList<String> getObservedEvents() {
			return observedEvents;
		}
		
		/**
		 * Get the list of observed arguments
		 * @return the list of observed arguments
		 */
		public ArrayList<Object> getObservedArgs() {
			return observedArgs;
		}
		
		/**
		 * Reset the list of observed events and return the previous list
		 * @return the previous list of observed events
		 */
		public ArrayList<String> resetObservedEvents() {
			ArrayList<String> clone = (ArrayList<String>) observedEvents.clone();
			observedEvents.clear();
			return clone;
		}
		
		/**
		 * Reset the list of observed arguments and return the previous list
		 * @return the previous list of observed arguments
		 */
		public ArrayList<Object> resetObservedArgs() {
			ArrayList<Object> clone = (ArrayList<Object>) observedArgs.clone();
			observedArgs.clear();
			return clone;
		}
	}
	
}
