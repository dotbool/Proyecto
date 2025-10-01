package martinezruiz.javier.teatrocallejero.models;

import com.google.firebase.firestore.Exclude;

import java.util.ArrayList;
import java.util.Date;

public class TheaterEvent {

    public enum TheaterEventState { OPEN, CLOSED, FINISHED }
    public enum TheaterEventCapacity { SMALL(4), MEDIUM(8), LARGE(12);

        TheaterEventCapacity(int capacity) {
            this.capacity = capacity;
        }
        private final int capacity;

        public int getCapacity() {
            return capacity;
        }
    }


    public TheaterEvent() {}

    public TheaterEvent(Location location, Long releaseDate, TheaterEventState state) {
        this.location = location;
        this.releaseDate = releaseDate;
        this.state = TheaterEventState.OPEN;
        participants = new ArrayList<>(TheaterEventCapacity.MEDIUM.getCapacity());
    }

    public Location getLocation() {
        return location;
    }

    public Long getReleaseDate() {
        return releaseDate;
    }

    public TheaterEventState getState() {
        return state;
    }

    //anotacón que excluye el campo en firebase
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    //No queremos que en Firebase sea guardado como campo al insertar un evento y para eso
    //usamos esta anotación. Los users de cada evento serán persistidos como subcolección para
    //que podamos consultarlos directamente
    @Exclude
    public ArrayList<User> getParticipants() {
        return participants;
    }

    public void setParticipants(ArrayList<User> participants) {
        this.participants = participants;
    }

    private Long releaseDate;
    private Location location;
    private TheaterEventState state;
    private String id;
    private ArrayList<User> participants;

}
