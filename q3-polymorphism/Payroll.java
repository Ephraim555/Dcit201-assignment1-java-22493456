// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 3
public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double totalPayroll = 0;
        for (Employee employee : staff) {
            totalPayroll += employee.calculatePay();
        }
        return totalPayroll;
    }

    public static double calculateBonus(Employee e) {
        return 0.1 * e.calculatePay();
    }

    public static double calculateBonus(Employee e, double percent) {
        return (percent / 100) * e.calculatePay();
    }

    public static void describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            System.out.println(e.getName() + "'s Hours Worked: " + h.getHoursWorked());
        } else if (e instanceof CommissionEmployee c) {
            System.out.println(e.getName() + "'s Total Sales: " + String.format("%.2f", c.getSalesTotal()));
        } else {
            System.out.println(e.getName() + " is on a fixed amount");
        }
    }
}
