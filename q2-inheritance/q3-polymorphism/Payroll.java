// Sharon Kwakye
// 22466365
// A department pays four kinds of staff: salaried staff, hourly workers, sales staff on commission, and interns. The payroll code should loop over a single Employee[] array and let each object work out its own pay.

public class Payroll {
    public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        if (staff == null) {
            return 0.0;
        }
        double total = 0.0;
        for (Employee employee : staff) {
            if (employee != null) {
                total += employee.calculatePay();
            }
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10.0);
    }

    public static double calculateBonus(Employee e, double percent) {
        if (e == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        if (percent < 0) {
            throw new IllegalArgumentException("Bonus percentage cannot be negative.");
        }
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e == null) {
            return "No employee record.";
        }
        if (e instanceof HourlyEmployee h) {
            return String.format("%s worked %.1f hours.", h.getName(), h.getHoursWorked());
        }
        if (e instanceof CommissionEmployee c) {
            return String.format("%s sold GHS %.2f.", c.getName(), c.getSalesTotal());
        }
        return String.format("%s is on a fixed amount.", e.getName());
    }
}
}
