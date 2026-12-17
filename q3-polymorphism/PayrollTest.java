// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee salariedEmployee = new Employee("Robert Mills", "EMP001", 3000.0);
        HourlyEmployee hourlyEmployee = new HourlyEmployee("John Mensah", "EMP002", 20.0, 170);
        CommissionEmployee commissionEmployee = new CommissionEmployee("Ama Serwaa", "EMP003", 1500.0, 5000.0, 0.1);
        Intern intern = new Intern("Kwame Nkrumah", "EMP004");

        Employee[] staffs = {salariedEmployee, hourlyEmployee, commissionEmployee, intern};

        for( Employee staff : staffs){
            System.out.println(staff.toString());
            System.out.println("10% Bonus for " + staff.getName()+ ": GHS "+ String.format("%.2f", Payroll.calculateBonus(staff)));
            System.out.println("Bonus of 20% for "+ staff.getName() + ": GHS "+ String.format("%.2f", Payroll.calculateBonus(staff, 20)));
            Payroll.describe(staff);
            System.out.println();
        }
        System.out.println("Total Payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staffs)));
    }
}
