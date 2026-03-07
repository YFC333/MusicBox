public class ERyder {
    private String bikeID;
    private int batteryLevel;
    private boolean isAvailable;
    private double kmDriven;
    public ERyder() {
        this.bikeID = "DEFAULT001";
        this.batteryLevel = 50;
        this.isAvailable = true;
        this.kmDriven = 0.0;
    }
    public ERyder(String bikeID, int batteryLevel, boolean isAvailable, double kmDriven) {
        this.bikeID = bikeID;
        this.batteryLevel = batteryLevel;
        this.isAvailable = isAvailable;
        this.kmDriven = kmDriven;
    }
    public void ride() {
        if (isAvailable && batteryLevel > 20) {
            System.out.println("可用");
        } else {
            System.out.println("不可用");
        }
    }
    public void printBikeDetails() {
        System.out.println("Bike ID: " + bikeID);
        System.out.println("Battery Level: " + batteryLevel + "%");
        System.out.println("Available: " + isAvailable);
        System.out.println("Kilometers Driven: " + kmDriven + " km");
    }
    public String getBikeID() {
        return bikeID;
    }
    public void setBikeID(String bikeID) {
        this.bikeID = bikeID;
    }
    public int getBatteryLevel() {
        return batteryLevel;
    }
    public void setBatteryLevel(int batteryLevel) {
        if (batteryLevel >= 0 && batteryLevel <= 100) {
            this.batteryLevel = batteryLevel;
        } else {
            System.out.println("电量必须在 0-100 之间");
        }
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    public double getKmDriven() {
        return kmDriven;
    }
    public void setKmDriven(double kmDriven) {
        this.kmDriven = kmDriven;
    }
}