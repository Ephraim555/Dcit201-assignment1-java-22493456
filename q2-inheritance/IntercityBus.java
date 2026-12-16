// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 2
public class IntercityBus extends Vehicle {
    private String company;
    
    public IntercityBus(String reg, int capacity, double baseFare, String company){
        super(reg, capacity, baseFare);
        this.company=company;
    }

    public String getCompany(){
        return this.company;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + " | Company: " + getCompany();
    }
}
