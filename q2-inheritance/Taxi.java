// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 1
public class Taxi extends Vehicle{
    private boolean isAirConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned){
        super(reg, 4, baseFare);
        this.isAirConditioned= airConditioned;
    }

    @Override
    public double calculateFare(){
        if (isAirConditioned == true){
            return super.calculateFare() + (0.2 * super.calculateFare());
        }
        return super.calculateFare;
    }
    @Override
    public String getDetails(){
        return super.getDetails() + " | Is airconditioned: " + isAirConditioned;
    }
}
