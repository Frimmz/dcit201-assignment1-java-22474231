
// Ernest Frimpong Junior
// 22474231
// Question 2 : VehicleTest

public class VehicleTest {
    public static void main (String[] args) {
        Vehicle[] vehicles = {
          new Trotro("GR-6448-24", 15, 10.00, "Madina - Lapaz"),
          new Taxi("GS-5738-13", 45.00, true),
          new IntercityBus("GT-3890-25", 55, 30.00, "OA Travels"),
          new VipBus("GE-2371-23", 40, 95.00, "VIP Jeoun", true)
        };

        double tripKm = 20.0;

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(vehicles[i].getDetails());
            System.out.println("Fare for " + tripKm + "km: GHS" + vehicles[i].calculateFare(tripKm));
            System.out.println();
        }
    }
}
