package martinezruiz.javier.teatrocallejero.persistence;

import android.content.Context;

import martinezruiz.javier.teatrocallejero.models.Location;
import martinezruiz.javier.teatrocallejero.models.Locations;
import martinezruiz.javier.teatrocallejero.utils.XmlReader;

public class LocationsRepository {

    public LocationsRepository(Context ctx) {
        this.ctx = ctx;
    }

    public Locations getLocations(){
        return null;
    }

    public Location getRandomLocation(){
        return XmlReader.getRandomLocation(ctx);
    }

    Context ctx;
}
