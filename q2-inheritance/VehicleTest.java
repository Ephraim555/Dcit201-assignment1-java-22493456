// Name: Ephraim Sowah-Ablorh SID: 22493456 QUESTION 2
public class VehicleTest {
    public static void main(String[] args) {
        Trotro trotro = new Trotro("GH-123-45", 30, 10.00, "Accra-Kumasi");
        Taxi taxi = new Taxi("GH-678-90", 15.00, true);
        IntercityBus intercitybus = new IntercityBus("GH-111-22", 50, 20.00, "Express");
        VipBus vipus = new VipBus("GH-333-44", 60, 25.00, "Premium", true);

        Vehicle[] vehicles= new Vehicle[4];
        vehicles[0] = trotro;
        vehicles[1] = taxi;
        vehicles[2]= intercitybus;
        vehicles[3] = vipus;

        for(Vehicle vehicle: vehicles){
            System.out.println(vehicle.getDetails());
            System.out.println("Fare for 20 km: " + String.format("%.2f",vehicle.calculateFare(20.00)));
        }
    }
}
