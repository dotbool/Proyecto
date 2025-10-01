package martinezruiz.javier.teatrocallejero.models;

public class EventUser {


    public enum Role { OTHER, ANTAGONIST, PROTAGONIST }
    public EventUser() {
    }

    public EventUser(String eventId, String userId) {
        this.eventId = eventId;
        this.userId = userId;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    private String eventId;
    private String userId;
    private Role role;
}
