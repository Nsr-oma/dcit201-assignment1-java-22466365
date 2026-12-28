// Sharon Kwakye
// 22466365
// Question 2 - Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle("GH-1234-21", 4, 5.0);
        System.out.println(vehicle.getDetails());
        System.out.println("Fare for 10 km: GHS " + vehicle.calculateFare(10));

        Taxi taxi = new Taxi("GH-5678-21", 5.0, true);
        System.out.println(taxi.getDetails());
        System.out.println("Fare for 10 km: GHS " + taxi.calculateFare(10));

        Trotro trotro = new Trotro("GH-9101-21", 12, 3.0, "Accra-Kumasi");
        System.out.println(trotro.getDetails());
        System.out.println("Fare for 10 km: GHS " + trotro.calculateFare(10));

        IntercityBus bus = new IntercityBus("GH-1122-21", 40, 10.0, "Star Bus Company");
        System.out.println(bus.getDetails());
    }
    
}
