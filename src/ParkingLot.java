public class ParkingLot {
    private ParkingSpot[] spots;
    private int count;

    public ParkingLot(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.spots = new ParkingSpot[capacity];
        this.count = 0;
    }

    public boolean add(ParkingSpot spot) {
        if (spot == null) throw new IllegalArgumentException("Spot cannot be null");
        if (count >= spots.length) return false;
        spots[count++] = spot;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (spots[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    spots[j] = spots[j + 1];
                }
                spots[--count] = null;
                return true;
            }
        }
        return false;
    }

    public ParkingSpot findById(int id) {
        for (int i = 0; i < count; i++) {
            if (spots[i].getId() == id) return spots[i];
        }
        return null;
    }

    public double averagePrice() {
        if (count == 0) return 0;
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += spots[i].getPricePerHour();
        }
        return sum / count;
    }

    public int countFree() {
        int free = 0;
        for (int i = 0; i < count; i++) {
            if (!spots[i].isOccupied()) free++;
        }
        return free;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("Parking lot is empty");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(spots[i]);
        }
    }
}