// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 3
public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId){
        this.name = name;
        this.staffId= staffId;
    }

    public String getName(){
        return name;
    }

    public String getStaffId(){
        return staffId;
    }

    public double calculatePay(){
        return monthlySalary;
    }

    public void setMonthlyPay(double amount){
        this.monthlySalary = amount;
    }

    public String getRole(){
        return "Salaried";
    }

    @Override
    public String toString(){
        return "Staff Name: " + this.name + "\n" + "Staff ID: " + this.staffId + "\n" + "Monthly Salary: " + calculatePay() + "\n" +"Role: " + getRole();
    }
}
