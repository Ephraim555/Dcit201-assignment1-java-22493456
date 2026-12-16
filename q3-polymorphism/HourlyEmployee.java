// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 3
public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private int hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, int hoursWorked){
        super(name, staffId);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay(){
        return (hourlyRate * 160) + (hourlyRate*1.5*(hoursWorked-160));
    }

    @Override
    public String getRole(){
        return "Hourly";
    }
}
