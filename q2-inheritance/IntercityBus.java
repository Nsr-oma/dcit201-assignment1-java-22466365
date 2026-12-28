// Sharon Kwakye
// 22466365
// Question 2 - Inheritance

public class IntercityBus extends Vehicle {
   
    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        if (company == null || company.isBlank()) {
            throw new IllegalArgumentException("Company cannot be blank.");
        }
        this.company = company.trim();
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
