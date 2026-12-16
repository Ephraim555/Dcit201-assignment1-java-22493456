// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 1
public class Trotro  extends Vehicle{
    private String route;
    
    public Trotro(String registrationNumber, int capacity, double baseFare, String route){
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km){
        return baseFare + (km * 0.8);
    }
    @Override
    public String getDetails(){
        return super.getDetails() + " | Route: " + this.route;
    }
}

