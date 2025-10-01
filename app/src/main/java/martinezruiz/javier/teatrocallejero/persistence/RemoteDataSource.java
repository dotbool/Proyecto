package martinezruiz.javier.teatrocallejero.persistence;

import com.google.firebase.firestore.FirebaseFirestore;

public class RemoteDataSource {


    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    public FirebaseFirestore getDb() {
        return db;
    }
}
