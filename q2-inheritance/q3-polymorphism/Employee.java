// Sharon Kwakye
// 22466365
// A department pays four kinds of staff: salaried staff, hourly workers, sales staff on commission, and interns. The payroll code should loop over a single Employee[] array and let each object work out its own pay.
    
public class Employee {
    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        if (staffId == null || staffId.isBlank()) {
            throw new IllegalArgumentException("Staff ID cannot be blank.");
        }
        if (monthlySalary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
        this.name = name.trim();
        this.staffId = staffId.trim();
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s): GHS %.2f", staffId, name, getRole(), calculatePay());
    }
}
