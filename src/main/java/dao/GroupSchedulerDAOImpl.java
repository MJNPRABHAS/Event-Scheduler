package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import beans.Event;
import beans.Group;
import beans.User;

public class GroupSchedulerDAOImpl implements GroupSchedulerDAO {
	
	Connection con;
	Statement stmt;
	PreparedStatement pstmt_reg, pstmt_addGroup, pstmt_addEvent, 
					  pstmt_updateEventPks, pstmt_insertEventPks; 
	ResultSet rs;
	static GroupSchedulerDAO groupSchedulerDAO;
	
	// Private constructor for Singleton pattern
	private GroupSchedulerDAOImpl() {
		try {
			con = DBConnection.getConnection(); 
			stmt = con.createStatement();
			
			// Prepared Statements
			pstmt_reg = con.prepareStatement("INSERT INTO users (regid, fname, lname, email, password, mobile, address) VALUES (?,?,?,?,?,?,?)");
			pstmt_addGroup = con.prepareStatement("INSERT INTO groups_table (group_id, group_name, creator_id) VALUES (?,?,?)");
			pstmt_addEvent = con.prepareStatement("INSERT INTO events (event_id, group_id, title, event_date, event_time, description, regid, is_completed) VALUES (?,?,?,?,?,?,?,?)");
			
			// Manual Event PK Sequence Update
			pstmt_insertEventPks = con.prepareStatement("INSERT INTO eventid_pks VALUES (?,?) ");
			pstmt_updateEventPks = con.prepareStatement("UPDATE eventid_pks SET event_id=? WHERE regid=?");
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static GroupSchedulerDAO getInstance() {
		if(groupSchedulerDAO == null)
			groupSchedulerDAO = new GroupSchedulerDAOImpl();
		return groupSchedulerDAO;
	}
	
	// --- User Methods ---

	@Override
	public int register(User user) {
		int regid = 0;
		try {
			// Auto-generate next regid
			rs = stmt.executeQuery("SELECT MAX(regid) FROM users");
			if(rs.next()) {
				regid = rs.getInt(1);
			}
			regid++;
			
			pstmt_reg.setInt(1, regid);
			pstmt_reg.setString(2, user.getFname());
			pstmt_reg.setString(3, user.getLname());
			pstmt_reg.setString(4, user.getEmail());
			pstmt_reg.setString(5, user.getPass()); 
			pstmt_reg.setLong(6, user.getMobile());
			pstmt_reg.setString(7, user.getAddress());
			
			if(pstmt_reg.executeUpdate() == 1)
				System.out.println("User registered successfully with ID: " + regid);
		} catch(Exception e) {
			e.printStackTrace();
		}
		return regid;
	}

	@Override
	public int login(String email, String pass) {
		int regid = 0;
		try {
			rs = stmt.executeQuery("SELECT regid FROM users WHERE email='" + email + "' AND password='" + pass + "'");
			if(rs.next()) {
				regid = rs.getInt(1);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return regid;
	}
	
	@Override
	public String getFLNameByRegId(int regId) {
		String flname = "";
		try {
			rs = stmt.executeQuery("SELECT fname, lname FROM users WHERE regid=" + regId);
			if(rs.next()) {
				flname = rs.getString(1) + " " + rs.getString(2);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return flname;
	}

	// --- Group Methods ---
	
	@Override
	public boolean addGroup(Group group, int regId) {
		int groupId = 0;
		boolean flag = false;
		try {
			// Auto-generate next group_id
			rs = stmt.executeQuery("SELECT MAX(group_id) FROM groups_table");
			if(rs.next()) {
				groupId = rs.getInt(1);
			}
			groupId++;
			
			pstmt_addGroup.setInt(1, groupId);
			pstmt_addGroup.setString(2, group.getGroupName());
			pstmt_addGroup.setInt(3, regId);
			
			if(pstmt_addGroup.executeUpdate() == 1) {
				System.out.println("Group added successfully with ID: " + groupId);
				flag = true;
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public List<Group> findAllGroupsByRegId(int regId) {
		List<Group> groupList = new ArrayList<>();
		try {
			rs = stmt.executeQuery("SELECT * FROM groups_table WHERE creator_id=" + regId);
			while(rs.next()) {
				Group group = new Group(rs.getInt("group_id"), rs.getString("group_name"), rs.getInt("creator_id"));
				groupList.add(group);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return groupList;
	}
	
	@Override
	public Group getGroupById(int groupId) {
		try {
			rs = stmt.executeQuery("SELECT group_name, creator_id FROM groups_table WHERE group_id=" + groupId);
			if (rs.next()) {
				return new Group(groupId, rs.getString("group_name"), rs.getInt("creator_id"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}


	// --- Event Methods ---
	
	@Override
	public boolean addEvent(Event event, int regid) {
		int eventId = 0;
		boolean isNew = true;
		boolean flag = false;
		int i, j = 0;
		
		try {
			// 1. Get next Event ID using manual sequence logic
			rs = stmt.executeQuery("SELECT event_id FROM eventid_pks WHERE regid=" + regid);
			if(rs.next()) {
				isNew = false;
				eventId = rs.getInt(1);
			}
			eventId++;
			event.setEventId(eventId); // Set the generated ID back to the event object
			
			con.setAutoCommit(false); // Start Transaction
			
			// 2. Insert Event
			pstmt_addEvent.setInt(1, eventId);
			pstmt_addEvent.setInt(2, event.getGroupId());
			pstmt_addEvent.setString(3, event.getTitle());
			pstmt_addEvent.setString(4, event.getEventDate());
			pstmt_addEvent.setString(5, event.getEventTime());
			pstmt_addEvent.setString(6, event.getDescription());
			pstmt_addEvent.setInt(7, event.getRegid()); 
			pstmt_addEvent.setInt(8, event.getIsCompleted()); 
			i = pstmt_addEvent.executeUpdate();
			
			// 3. Update/Insert Event PK Sequence
			if(isNew) {
				pstmt_insertEventPks.setInt(1, event.getRegid()); 
				pstmt_insertEventPks.setInt(2, eventId);
				j = pstmt_insertEventPks.executeUpdate();
			} else {
				pstmt_updateEventPks.setInt(1, eventId);
				pstmt_updateEventPks.setInt(2, event.getRegid()); 
				j = pstmt_updateEventPks.executeUpdate();
			}
			
			// 4. Commit/Rollback Transaction
			if(i == 1 && j == 1) {
				con.commit();
				flag = true;
			} else {
				con.rollback();
			}
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			try { if (con != null) con.setAutoCommit(true); } catch (SQLException e) { e.printStackTrace(); }
		}
		return flag;
	}

	@Override
	public List<Event> findAllEventsByRegId(int regid) {
		List<Event> eventList = new ArrayList<>();
		try {
			// Fetch all events created by the user, ordered by date/time
			rs = stmt.executeQuery("SELECT * FROM events WHERE regid=" + regid + " ORDER BY event_date, event_time");
			while(rs.next()) {
				Event event = new Event(
					rs.getInt("event_id"),
					rs.getInt("group_id"),
					rs.getString("title"),
					rs.getString("event_date"),
					rs.getString("event_time"),
					rs.getString("description"),
					rs.getInt("regid"),
					rs.getInt("is_completed")
				);
				eventList.add(event);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return eventList;
	}
	
	@Override
	public boolean markEventCompleted(int eventId, int regid) {
		boolean flag = false;
		try {
			// Status 3 means 'Completed'
			int i = stmt.executeUpdate("UPDATE events SET is_completed=3 WHERE event_id=" + eventId + " AND regid=" + regid);
			if(i == 1) {
				flag = true;
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
}