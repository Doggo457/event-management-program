package Event_Management;

public class Events {
	
	private int startTime;
	
	private int duration;
	
	private int eventId;
	
	private String eventName;
	
	private int Capacity;
	
	private int amountAttendees;
	
	
	public int getStartTime() {
		return startTime;
	}




	public void setStartTime(int startTime) {
		this.startTime = startTime;
	}




	public int getDuration() {
		return duration;
	}




	public void setDuration(int duration) {
		this.duration = duration;
	}




	public int getEventId() {
		return eventId;
	}




	public void setEventId(int eventId) {
		this.eventId = eventId;
	}




	public String getEventName() {
		return eventName;
	}




	public void setEventName(String eventName) {
		this.eventName = eventName;
	}




	public int getCapacity() {
		return Capacity;
	}




	public void setCapacity(int capacity) {
		Capacity = capacity;
	}




	public int getAmountAttendees() {
		return amountAttendees;
	}




	public void setAmountAttendees(int amountAttendees) {
		this.amountAttendees = amountAttendees;
	}
	
	
	
	public Events() {
		
	}
	
}