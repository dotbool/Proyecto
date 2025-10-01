package martinezruiz.javier.teatrocallejero.models;

import java.util.List;

public class TheaterEventWithUsers {

    public TheaterEventWithUsers() {
    }

    public TheaterEventWithUsers(TheaterEvent event, List<User> users) {
        this.event = event;
        this.users = users;
    }



    public TheaterEvent getEvent() {
        return event;
    }

    public void setEvent(TheaterEvent event) {
        this.event = event;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    private TheaterEvent event;
    private List<User> users;
}
