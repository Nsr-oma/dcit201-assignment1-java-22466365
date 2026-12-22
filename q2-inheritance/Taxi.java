// Sharon Kwakye
// 22466365
// A transport company runs trotros, taxis, intercity buses and VIP buses. All vehicles have a registration number, a capacity and a base fare, but each type works out its fare differently. Use inheritance so that the shared code is written once.

public class Taxi extends Vehicle{
   
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        return airConditioned ? fare * 1.20 : fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
