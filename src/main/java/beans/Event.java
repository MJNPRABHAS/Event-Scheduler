package beans;

public class Event {
    private int eventId;
    private int groupId; 
    private String title;
    private String eventDate;
    private String eventTime; 
    private String description; 
    private int regid; // Maps to user's regid (creator)
    private int isCompleted; // 1=Not Started, 2=In Progress, 3=Completed
    
    public Event() { super(); }
    
    public Event(int eventId, int groupId, String title, String eventDate, String eventTime, String description, int regid, int isCompleted) {
        this.eventId = eventId;
        this.groupId = groupId;
        this.title = title;
        this.eventDate = eventDate;
        this.eventTime = eventTime;
        this.description = description;
        this.regid = regid;
        this.isCompleted = isCompleted;
    }

    // Getters and Setters
    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }
    public int getGroupId() { return groupId; }
    public void setGroupId(int groupId) { this.groupId = groupId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getEventDate() { return eventDate; }
    public void setEventDate(String eventDate) { this.eventDate = eventDate; }
    public String getEventTime() { return eventTime; }
    public void setEventTime(String eventTime) { this.eventTime = eventTime; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getRegid() { return regid; }
    public void setRegid(int regid) { this.regid = regid; }
    public int getIsCompleted() { return isCompleted; }
    public void setIsCompleted(int isCompleted) { this.isCompleted = isCompleted; }
}