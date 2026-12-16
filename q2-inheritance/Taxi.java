// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 2
public class Taxi extends Vehicle{
    private boolean isAirConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned){
        super(reg, 4, baseFare);
        this.isAirConditioned= airConditioned;
    }

    @Override
    public double calculateFare(double km){
        if (isAirConditioned == true){
            return super.calculateFare(km) + (0.2 * super.calculateFare(km));
        }
        return super.calculateFare(km);
    }
    @Override
    public String getDetails(){
        return super.getDetails() + " | Is airconditioned: " + isAirConditioned;
    }
}
