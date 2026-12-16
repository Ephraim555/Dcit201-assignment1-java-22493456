// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 3
public class CommisionEmployee extends Employee{
    private double baseSalary;
    private int salesTotal;
    private double commissionRate;

    public CommisionEmployee(String name, String staffId, double baseSalary, int salesTotal, double commissionRate){
        super(name, staffId);
        this.baseSalary=baseSalary;
        this.salesTotal=salesTotal;
        this.commissionRate=commissionRate;
    }

    @Override
    public double calculatePay(){
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override 
    public String getRole(){
        return "Commission";
    }
}
