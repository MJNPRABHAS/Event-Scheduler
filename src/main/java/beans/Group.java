package beans;

public class Group {
    private int groupId;
    private String groupName;
    private int creatorId; // Maps to user's 'regid'
    
    public Group() { super(); }
    
    public Group(int groupId, String groupName, int creatorId) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.creatorId = creatorId;
    }
    
    // Getters and Setters
    public int getGroupId() { return groupId; }
    public void setGroupId(int groupId) { this.groupId = groupId; }
    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }
    public int getCreatorId() { return creatorId; }
    public void setCreatorId(int creatorId) { this.creatorId = creatorId; }
}