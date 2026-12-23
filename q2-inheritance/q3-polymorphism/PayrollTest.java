// Sharon Kwakye
// 22466365
// A department pays four kinds of staff: salaried staff, hourly workers, sales staff on commission, and interns. The payroll code should loop over a single Employee[] array and let each object work out its own pay.

public class PayrollTest {
    public class PayrollTest {

    public static void main(String[] args) {
        Employee salaried = new Employee("Ama Mensah", "EMP-001", 4500.0);
        Employee hourly = new HourlyEmployee("Kwame Boateng", "EMP-002", 35.0, 175.0);
        Employee commission = new CommissionEmployee("Efua Owusu", "EMP-003", 2000.0, 18000.0, 0.05);
        Employee intern = new Intern("Kojo Antwi", "EMP-004");

        Employee[] staff = { salaried, hourly, commission, intern };

        System.out.println("=== Staff Payroll ===");
        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n=== Bonus Check (Commission Employee) ===");
        System.out.printf("Default 10%% bonus: GHS %.2f%n", Payroll.calculateBonus(commission));
        System.out.printf("Custom 15%% bonus: GHS %.2f%n", Payroll.calculateBonus(commission, 15.0));

        System.out.println("\n=== Descriptions ===");
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
}
