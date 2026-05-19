import java.util.ArrayList;

public class City {
    private String name;
    private double latitude;
    private double longitude;
    private ArrayList<Connection> connections;

    public City(String name, double latitude, double longitude) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.connections = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public ArrayList<Connection> getConnections() {
        return connections;
    }

    @Override
    public String toString() {
        return name + "  " + latitude + " " + longitude;
    }

    public void addConnection(City cityToConnect) {
        if (cityToConnect == this) {
            System.out.println("Eine Stadt kann nicht mit sich selbst verknüpft werden.");
            return;
        }

        Connection connection = new Connection(this, cityToConnect);
        this.connections.add(connection);
        cityToConnect.connections.add(connection);
    }

    public Route getRouteTo(City destination) {
        return Route.getShortestRoute(this, destination);
    }
}

