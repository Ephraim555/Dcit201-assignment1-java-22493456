// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 2
public class VipBus extends IntercityBus{
    private boolean hasWifi;

    public VipBus(String reg, int capacity, double baseFare, String company, boolean hasWifi){
        super(reg, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km){
        return 1.5 * super.calculateFare(km);
    }
    @Override
    public String getDetails(){
        return super.getDetails() + " | Has Wifi: " + hasWifi;
    }
}