public class ParkingSpotTest {
    public static void main(String[] args) {
        ParkingSpot s1 = new ParkingSpot("A-1", 600);
        check("fields saved", s1.getCode().equals("A-1") && s1.getPricePerHour() == 600);

        ParkingSpot s2 = new ParkingSpot("A-2");
        check("default price is 500", s2.getPricePerHour() == 500);

        check("occupy works", s1.occupy() && !s1.occupy());
        check("release works", s1.release() && !s1.isOccupied());
        check("calculate cost", s1.calculateCost(3) == 1800);

        ParkingSpot free = new ParkingSpot("F-1", 0);
        check("zero price accepted", free.getPricePerHour() == 0);

        ParkingLot lot = new ParkingLot(1);
        check("full lot rejects second", lot.add(s1) && !lot.add(s2));

        try {
            new ParkingSpot("X-1", -50);
            check("negative price rejected", false);
        } catch (IllegalArgumentException e) {
            check("negative price rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}