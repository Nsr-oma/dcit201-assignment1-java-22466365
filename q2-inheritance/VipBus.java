// Sharon Kwakye
// 22466365
// Question 2 - Inheritance

public class VipBus extends Vehicle {
   
    private final String company;
    private final boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare);
        if (company == null || company.isBlank()) {
            throw new IllegalArgumentException("Company cannot be blank.");
        }
        this.company = company.trim();
        this.hasWifi = hasWifi;
    }

    public String getCompany() {
        return company;
    }

    public boolean hasWifi() {
        return hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        return hasWifi ? fare * 1.15 : fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company + " | WiFi: " + (hasWifi ? "Yes" : "No");
    }
    
}
