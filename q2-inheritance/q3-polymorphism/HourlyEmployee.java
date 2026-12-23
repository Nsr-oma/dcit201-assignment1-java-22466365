// Sharon Kwakye
// 22466365
// A department pays four kinds of staff: salaried staff, hourly workers, sales staff on commission, and interns. The payroll code should loop over a single Employee[] array and let each object work out its own pay.

public class HourlyEmployee extends Employee {
    public class HourlyEmployee extends Employee {

    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        if (hourlyRate < 0 || hoursWorked < 0) {
            throw new IllegalArgumentException("Rate and hours cannot be negative.");
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        double regularHours = Math.min(hoursWorked, 160.0);
        double overtimeHours = Math.max(0.0, hoursWorked - 160.0);
        return (regularHours * hourlyRate) + (overtimeHours * hourlyRate * 1.5);
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
}
