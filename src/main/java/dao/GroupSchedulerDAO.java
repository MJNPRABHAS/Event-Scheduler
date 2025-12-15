package dao;

import java.util.List;
import beans.User;
import beans.Group;
import beans.Event;

public interface GroupSchedulerDAO {
	
	// User Management
	public abstract int register(User user);
	public abstract int login(String email, String pass);
	public abstract String getFLNameByRegId(int regId);
	
	// Group Management
	public abstract boolean addGroup(Group group, int regId);
	public abstract List<Group> findAllGroupsByRegId(int regId);
	public abstract Group getGroupById(int groupId);

	// Event Management
	public abstract boolean addEvent(Event event, int regid);
	public abstract List<Event> findAllEventsByRegId(int regid); 
	public abstract boolean markEventCompleted(int eventId, int regid);
}