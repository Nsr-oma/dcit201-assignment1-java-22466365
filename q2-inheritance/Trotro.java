// Sharon Kwakye
// 22466365
// Question 2 - Inheritance

public class Trotro extends Vehicle{
   
    private final String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        if (route == null || route.isBlank()) {
            throw new IllegalArgumentException("Route cannot be blank.");
        }
        this.route = route.trim();
    }

    public String getRoute() {
        return route;
    }

    @Override
    public double calculateFare(double km) {
        if (km < 0) {
            throw new IllegalArgumentException("Distance cannot be negative.");
        }
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}
