package martinezruiz.javier.teatrocallejero.models;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import java.util.List;

public class Locations {

    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "location")
    private List<Location> locations;

    public Locations() {}

    public List<Location> getLocations() {
        return locations;
    }

    public void setLocations(List<Location> locations) {
        this.locations = locations;
    }
}
