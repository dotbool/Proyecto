package martinezruiz.javier.teatrocallejero.utils;

import android.content.Context;
import android.util.Log;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import java.io.InputStream;
import java.util.List;
import java.util.Random;

import martinezruiz.javier.teatrocallejero.R;
import martinezruiz.javier.teatrocallejero.models.Location;
import martinezruiz.javier.teatrocallejero.models.Locations;

public class XmlReader {

    public static Location getRandomLocation(Context context) {
        try {
            // Abrir archivo desde res/raw
            InputStream inputStream = context.getResources().openRawResource(R.raw.locations);

            // Crear XmlMapper de Jackson
            XmlMapper xmlMapper = new XmlMapper();

            // Parsear XML a objeto User
            Locations locations = xmlMapper.readValue(inputStream, Locations.class);
            if(locations!=null && !locations.getLocations().isEmpty()){
                Random random = new Random();
                int randomIndex = random.nextInt(locations.getLocations().size());
                return locations.getLocations().get(randomIndex);
            }
            else {
                return null;
            }

        } catch (Exception e) {
            Log.e("XML", "Error al leer el XML", e);
            return null;
        }
    }
}
