// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 3
public class Payroll {

    public static double totalPayroll(Employee[] staff){
        double totalPayroll = 0;
        for (Employee employee : staff){
            totalPayroll += employee.calculatePay();
        }
        return totalPayroll;
    }

    public static double calculateBonus(Employee e){
        return 0.1 * e.calculatePay();
    }
    public static double calculateBonus(Employee e, double percent){
        return percent * e.calculatePay();
    }
    public static String describe(Employee e){
        return "";
        
    }
}
