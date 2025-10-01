package martinezruiz.javier.teatrocallejero.persistence;

import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Single;
import martinezruiz.javier.teatrocallejero.models.TheaterEvent;
import martinezruiz.javier.teatrocallejero.models.TheaterEventWithUsers;
import martinezruiz.javier.teatrocallejero.models.User;

public interface FireBaseRepository {

    Completable insertTheaterEvent(TheaterEvent theaterEvent);
    Single<List<TheaterEvent>> getTheaterEventList();
    Single<List<String>> getUsersFromEvent(String eventId);
    Single<List<String>> getEventsFromUser(String userId);
    Single<List<User>> getUsersByIds(List<String> userId);
    Single<List<TheaterEventWithUsers>> getEventsWithUsers();






}
