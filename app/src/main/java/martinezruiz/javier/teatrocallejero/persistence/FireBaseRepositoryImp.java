package martinezruiz.javier.teatrocallejero.persistence;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldPath;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.core.SingleOnSubscribe;
import martinezruiz.javier.teatrocallejero.models.EventUser;
import martinezruiz.javier.teatrocallejero.models.TheaterEvent;
import martinezruiz.javier.teatrocallejero.models.TheaterEventWithUsers;
import martinezruiz.javier.teatrocallejero.models.User;

public class FireBaseRepositoryImp implements FireBaseRepository{


    public FireBaseRepositoryImp(RemoteDataSource remoteDataSource) {
        this.remoteDataSource = remoteDataSource;
    }

    @Override
    public Completable insertTheaterEvent(TheaterEvent theaterEvent) {
        String path = "events/";
        return Completable.create(emitter -> {
        DocumentReference docRef = remoteDataSource.getDb().collection(path).document();
        theaterEvent.setId(docRef.getId());
        docRef.set(theaterEvent)
                    .addOnSuccessListener(avoid ->{
                        Log.d(TAG, "insertTheaterEvent: " +theaterEvent.getId());
                        emitter.onComplete();})
                    .addOnFailureListener(error ->{
                        emitter.onError(new Throwable());
                        Log.d(TAG, "insertTheaterEvent: "+ Objects.requireNonNull(error.getMessage()));

                    });
        });

    }


    public Single<User> insertUser(User user){

        return Single.create( emitter -> {
                DocumentReference docRef = remoteDataSource.getDb().collection("users").document();
                user.setId(docRef.getId());
                docRef.set(user)
                        .addOnSuccessListener(aVoid ->{
                            emitter.onSuccess(user);
                        })
                        .addOnFailureListener(emitter::onError);
                });
    };

    public Completable registerUserOnTheaterEvent(String userId, String eventId){

        return Completable.create(emitter ->{

        });
    }

//    /**
//     * Registra en evento_userId sin el rol
//     * @param userId
//     * @param eventId
//     * @return
//     */
//    public Completable registerUserOnTheaterEvent(String userId, String eventId){
//        return Completable.create(emitter -> {
//            DocumentReference docRef = remoteDataSource.getDb()
//                    .collection("events_users")
//                    .document(String.join("_", eventId, userId));
//            docRef.set(new EventUser(eventId, userId)).addOnSuccessListener(new OnSuccessListener<Void>() {
//                @Override
//                public void onSuccess(Void unused) {
//                    emitter.onComplete();
//                }
//            }).addOnFailureListener(new OnFailureListener() {
//                @Override
//                public void onFailure(@NonNull Exception e) {
//                    emitter.onError(e);
//                }
//            });
//        });
//    }

    public class FirestoreRxHelper {

        public static <T> Observable<T> fromTask(Task<T> task) {
            return Observable.create(emitter -> {
                task.addOnSuccessListener(emitter::onNext)
                        .addOnFailureListener(emitter::onError)
                        .addOnCompleteListener(t -> emitter.onComplete());
            });
        }
    }



    @Override
    public Single<List<TheaterEvent>> getTheaterEventList() {
        return Single.create( emitter -> {

//            DocumentSnapshot -> es un doc
//            QueryDocumentSnapshot -> es una colecicion de tipo documentsnapshot
            remoteDataSource.getDb().collection("events")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    List<TheaterEvent> events = new ArrayList<>();
                    for (DocumentSnapshot doc : queryDocumentSnapshots) {

                        TheaterEvent event = doc.toObject(TheaterEvent.class);
                        events.add(event);
                    }
                    emitter.onSuccess(events);

                }).addOnFailureListener(emitter::onError);

                });


    }

    @Override
    public Single<List<String>> getUsersFromEvent(String eventId) {
        return Single.create(emitter->{
            remoteDataSource.getDb().collection("events_users")
                    .whereEqualTo("eventId", eventId)
                    .get().addOnSuccessListener(queryDocumentSnapshots -> {
                        List<String> usersId = new ArrayList<>();
                        for(DocumentSnapshot doc: queryDocumentSnapshots){
                            usersId.add(doc.getString("userId"));
                        }
                        emitter.onSuccess(usersId);

                    }
                    ).addOnFailureListener(emitter::onError);


        });
    }

    @Override
    public Single<List<String>> getEventsFromUser(String userId) {
        return null;
    }

    @Override
    public Single<List<User>> getUsersByIds(List<String> userIds) {
        if (userIds.isEmpty()) return Single.just(Collections.emptyList());
        return Single.create( emitter -> {
            remoteDataSource.getDb()
                    .collection("users")
                    .whereIn(FieldPath.documentId(), userIds)
                    .get()
                    .addOnSuccessListener(querySnapshot -> {
                        List<User> users = new ArrayList<>();
                        for (DocumentSnapshot doc : querySnapshot.getDocuments()) {
                            User user = doc.toObject(User.class);
//                            user.id = doc.getId();
                            users.add(user);
                        }
                        emitter.onSuccess(users);
                    })
                    .addOnFailureListener(emitter::onError);
        });
    }

//    @Override
//    public Single<List<TheaterEventWithUsers>> getEventsWithUsers() {
//        List<TheaterEventWithUsers> list = new ArrayList<>();
    @Override
    public Single<List<TheaterEventWithUsers>> getEventsWithUsers() {
            return getTheaterEventList()
                    .flattenAsObservable(events -> events) // convertir List<Event> en Observable<Event>
                    .flatMapSingle(event ->
                            getUsersFromEvent(event.getId())
                                    .flatMap(this::getUsersByIds)
                                    .map(users -> new TheaterEventWithUsers(event, users))
                    )
                    .toList(); // volver a List<EventWithUsers>
        }


    RemoteDataSource remoteDataSource;
    private static final String TAG = "Repository";


}
