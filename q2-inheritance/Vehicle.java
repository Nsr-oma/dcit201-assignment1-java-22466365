// Sharon Kwakye
// 22466365
// A transport company runs trotros, taxis, intercity buses and VIP buses. All vehicles have a registration number, a capacity and a base fare, but each type works out its fare differently. Use inheritance so that the shared code is written once.
public class Vehicle {

    public static final double RATE_PER_KM = 1.50;

    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        if (registrationNumber == null || registrationNumber.isBlank()) {
            throw new IllegalArgumentException("Registration number cannot be blank.");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        if (baseFare < 0) {
            throw new IllegalArgumentException("Base fare cannot be negative.");
        }
        this.registrationNumber = registrationNumber.trim();
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        if (km < 0) {
            throw new IllegalArgumentException("Distance cannot be negative.");
        }
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return String.format("Reg: %s | Capacity: %d", registrationNumber, capacity);
    }
}
