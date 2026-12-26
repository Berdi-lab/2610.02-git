public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(2);
        ParkingSpot s1 = new ParkingSpot("A-1", 600);
        ParkingSpot s2 = new ParkingSpot("A-2");

        lot.add(s1);
        lot.add(s2);
        System.out.println("Add when full: " + lot.add(new ParkingSpot("A-3")));

        s1.occupy();
        System.out.println("All spots:");
        lot.printAll();

        System.out.println("Cost for 2h (A-1): " + s1.calculateCost(2));
        System.out.println("Average price: " + lot.averagePrice());
        System.out.println("Free spots: " + lot.countFree());
        System.out.println("Find ID 1: " + lot.findById(s1.getId()));

        s1.release();
        lot.removeById(s2.getId());
        System.out.println("After remove:");
        lot.printAll();

        try {
            new ParkingSpot("B-1", -100);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}