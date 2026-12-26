public class ParkingSpot {
    private static int nextId = 1;

    private final int id;
    private String code;
    private double pricePerHour;
    private boolean occupied;

    public ParkingSpot(String code, double pricePerHour) {
        this.id = nextId++;
        setCode(code);
        setPricePerHour(pricePerHour);
        this.occupied = false;
    }

    public ParkingSpot(String code) {
        this(code, 500.0);
    }

    public int getId() { return id; }
    public String getCode() { return code; }
    public double getPricePerHour() { return pricePerHour; }
    public boolean isOccupied() { return occupied; }

    public void setCode(String code) {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Code cannot be empty");
        }
        this.code = code;
    }

    public void setPricePerHour(double pricePerHour) {
        if (pricePerHour < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.pricePerHour = pricePerHour;
    }

    public boolean occupy() {
        if (occupied) return false;
        occupied = true;
        return true;
    }

    public boolean release() {
        if (!occupied) return false;
        occupied = false;
        return true;
    }

    public double calculateCost(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Hours must be positive");
        }
        return pricePerHour * hours;
    }

    @Override
    public String toString() {
        return "Spot{id=" + id + ", code='" + code + "', price=" + pricePerHour + ", occupied=" + occupied + "}";
    }
}