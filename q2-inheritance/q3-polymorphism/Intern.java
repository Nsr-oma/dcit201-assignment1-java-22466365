// Sharon Kwakye
// 22466365
// A department pays four kinds of staff: salaried staff, hourly workers, sales staff on commission, and interns. The payroll code should loop over a single Employee[] array and let each object work out its own pay.

public class Intern extends Employee {
   public class Intern extends Employee {

    public static final double FIXED_STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, FIXED_STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
}
