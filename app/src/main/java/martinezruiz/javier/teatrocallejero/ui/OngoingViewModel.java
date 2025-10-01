package martinezruiz.javier.teatrocallejero.ui;

import static androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewmodel.ViewModelInitializer;

import java.util.Date;
import java.util.List;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.internal.operators.single.SingleFlatMap;
import io.reactivex.rxjava3.schedulers.Schedulers;
import martinezruiz.javier.teatrocallejero.TeatroCallejeroApplication;
import martinezruiz.javier.teatrocallejero.models.Location;
import martinezruiz.javier.teatrocallejero.models.TheaterEvent;
import martinezruiz.javier.teatrocallejero.models.TheaterEventWithUsers;
import martinezruiz.javier.teatrocallejero.models.User;
import martinezruiz.javier.teatrocallejero.persistence.FireBaseRepositoryImp;
import martinezruiz.javier.teatrocallejero.persistence.LocationsRepository;
import martinezruiz.javier.teatrocallejero.utils.XmlReader;

public class OngoingViewModel extends ViewModel {



    public static final ViewModelInitializer<OngoingViewModel> initializer = new ViewModelInitializer<>(
            OngoingViewModel.class,
            creationExtras -> {
                TeatroCallejeroApplication app = (TeatroCallejeroApplication)  creationExtras.get(APPLICATION_KEY);
                assert app != null;
                return new OngoingViewModel(app.appContainer.fireBaseRepository, app.appContainer.locationsRepository);
            }
    );
    public OngoingViewModel(FireBaseRepositoryImp repository, LocationsRepository locationsRepository) {
        this.fireBaseRepositoryImp = repository;
        eventList = new MutableLiveData<>();

        Location location = locationsRepository.getRandomLocation();
        disposables.add(repository.insertTheaterEvent(
                new TheaterEvent(location,
                        new Date().getTime(),
                        TheaterEvent.TheaterEventState.OPEN))
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe());

//        disposables.add(repository.insertUser(new User("luckyluck@gmail.com", "pass00"))
//                .subscribeOn(Schedulers.io())
//                .observeOn(AndroidSchedulers.mainThread())
//                .subscribe(
//                        user-> Log.d(TAG, "OngoingViewModel: "+user.getEmail()),
//                        error-> Log.d(TAG, "OngoingViewModel: "+error.getMessage())));



//        disposables.add(repository.getEventsWithUsers()
//                .observeOn(Schedulers.io())
//                .subscribeOn(AndroidSchedulers.mainThread())
//                .subscribe( listaFinal ->{
//
//                    for(TheaterEventWithUsers event: listaFinal){
//                        Log.d(TAG, "Evento: "+ event.getEvent().getLocation().getName());
//                        for(User user: event.getUsers()){
//                            Log.d(TAG, "User: "+ user.getEmail());
//                        }
//                    }
//
//                }));

//        disposables.add(repository.getEventsWithUsers()
//                        .subscribeOn(Schedulers.io())
//                        .observeOn(AndroidSchedulers.mainThread())
//                        .subscribe(lista->{
//                            for(TheaterEventWithUsers items: lista){
//                                Log.d(TAG, "OngoingViewModel: "+items.getEvent().getLocation().getName()+"_"+items.getUsersId().size());
//                            }
//                        }));

//        disposables.add(repository.getUsersFromEvent("evento1759066125833").subscribe(s->{
//            s.stream().forEach(System.out::println);
//        }));
    }

    public LiveData<List<TheaterEvent>> getEventList(){ return eventList;}
    MutableLiveData<List<TheaterEvent>> eventList;

    CompositeDisposable disposables = new CompositeDisposable();
    private final FireBaseRepositoryImp fireBaseRepositoryImp;
    private static final String TAG = "OngoingViewModel";

}