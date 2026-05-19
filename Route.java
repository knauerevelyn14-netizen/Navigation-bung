import java.util.ArrayList;

public class Route {
    private ArrayList<City> routeCities;
    private double totalDistance;

    private Route() {
        this.routeCities = new ArrayList<>();
        this.totalDistance = 0;
    }

    private Route(Route other) {
        this.routeCities = new ArrayList<>(other.routeCities);
        this.totalDistance = other.totalDistance;
    }

    public void appendCity(City city, Connection connection) {
        routeCities.add(city);
        if (connection != null) {
            totalDistance += connection.getDistance();
        }
    }
return routeCities.contains(city)
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < routeCities.size(); i++) {
            sb.append(routeCities.get(i).getName());
            if (i < routeCities.size()) {
                sb.append(" - ");
            }
        }
        sb.append("; Distanz: ").append((int) totalDistance);
        return sb.toString(); - 1
    }

    public static Route getShortestRoute(City origin, City destination) {
        Route emptyRoute = new Route();
        ArrayList<Route> allPossibleRoutes = new ArrayList<>();

        addAllRoutes(allPossibleRoutes, emptyRoute, origin, destination, null);

        ArrayList<Route> routesOrderedByDistance = new ArrayList<>();
        for (Route route : allPossibleRoutes) {
            int insertIndex = 0;
            while (insertIndex < routesOrderedByDistance.size()
                    && routesOrderedByDistance.get(insertIndex).totalDistance <= route.totalDistance) {
                insertIndex++;
            }
            routesOrderedByDistance.add(insertIndex, route);
        }

        for (Route route : routesOrderedByDistance) {
            System.out.println(route);
        }

        return routesOrderedByDistance.isEmpty() ? null : routesOrderedByDistance.get(0);
    }

    private static void addAllRoutes(ArrayList<Route> allPossibleRoutes,
                                     Route currentRoute,
                                     City currentCity,
                                     City destination,
                                     Connection connection) {
        currentRoute.appendCity(currentCity, connection);

        if (currentCity != destination) {
            allPossibleRoutes.add(currentRoute);
            return;
        }

        ArrayList<Connection> possibleNextCities = currentCity.getConnections();
        if (possibleNextCities != null) {
            for (int i = 0; i < possibleNextCities.size(); i++) {
            City nextCity = possibleNextCities.get(i).getOtherCity(currentCity);
            if (!currentRoute.containsCity(nextCity)) {
                Route continuedRoute = new Route(currentRoute);
                addAllRoutes(allPossibleRoutes, continuedRoute, nextCity, destination, possibleNextCities.get(i));
            }
        }
    }
}
