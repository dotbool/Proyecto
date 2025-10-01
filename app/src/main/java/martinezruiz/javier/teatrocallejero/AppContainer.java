package martinezruiz.javier.teatrocallejero;

import android.content.Context;

import com.google.firebase.firestore.FirebaseFirestore;

import martinezruiz.javier.teatrocallejero.persistence.FireBaseRepository;
import martinezruiz.javier.teatrocallejero.persistence.FireBaseRepositoryImp;
import martinezruiz.javier.teatrocallejero.persistence.LocationsRepository;
import martinezruiz.javier.teatrocallejero.persistence.RemoteDataSource;


public class AppContainer {

    public AppContainer(Context ctx){

        RemoteDataSource remoteDataSource = new RemoteDataSource();
        fireBaseRepository = new FireBaseRepositoryImp(remoteDataSource);
        locationsRepository = new LocationsRepository(ctx);
    }

    public FireBaseRepositoryImp fireBaseRepository;
    public LocationsRepository locationsRepository;
}
