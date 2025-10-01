package martinezruiz.javier.teatrocallejero.models;

public class Location {

    public Location() {
    }

    public Location(Float latitude, Float longitude, String name, String image) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.name = name;
        this.image = image;

    }

    public Float getLatitude() {
        return latitude;
    }

    public Float getLongitude() {
        return longitude;
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    private String name;
    private Float latitude;
    private Float longitude;
    private String image;
}
