public class ERyder2 {
    public static final String COMPANY_NAME = "ERyder2";
    public static final double BASE_FARE = 1.0;
    public static final double PER_MINUTE_FARE = 0.5;
    private final String LINKED_ACCOUNT;
    private final String LINKED_PHONE_NUMBER;



    private String bikeIDplus;
    private int batteryLevel;
    private boolean isAvailable;
    private double kmDriven;
    private int allUsageMin;
    private double totalFare;
    public ERyder2(String bikeIDplus, int batteryLevel, boolean isAvailable, double kmDriven) {
        this.bikeIDplus = bikeIDplus;
        this.batteryLevel = batteryLevel;
        this.isAvailable = isAvailable;
        this.kmDriven = kmDriven;
        this.LINKED_ACCOUNT = "guest_user";
        this.LINKED_PHONE_NUMBER = "1234567890";

    }
    public ERyder2(String bikeIDplus, int batteryLevel, boolean isAvailable, double kmDriven,
                  String linkedAccount, String linkedPhoneNumber) {
        this.bikeIDplus = bikeIDplus;
        this.batteryLevel = batteryLevel;
        this.isAvailable = isAvailable;
        this.kmDriven = kmDriven;
        this.LINKED_ACCOUNT = linkedAccount;
        this.LINKED_PHONE_NUMBER = linkedPhoneNumber;


    }
    public void ride() {
        if (isAvailable && batteryLevel > 0) {
            System.out.println("The bike is available for ride.");

        } else {
            System.out.println("The bike is not available for ride.");
        }
    }
    public void printBikeDetails() {
        System.out.println("Bike ID: " + bikeIDplus);
        System.out.println("Battery Level: " + batteryLevel + "%");
        System.out.println("Is Available: " + isAvailable);
        System.out.println("Total KM Driven: " + kmDriven + " km");

    }
    public void printRideDetails(int useMin) {
        this.totalFare = calculateFare(useMin);
        this.allUsageMin = useMin;
        System.out.println("=== ERyder Ride Details ===");
        System.out.println("Linked Account: " + LINKED_ACCOUNT);
        System.out.println("Linked Phone Number: " + LINKED_PHONE_NUMBER);
        System.out.println("Bike ID: " + bikeIDplus);
        System.out.println("Total Usage Time: " + allUsageMin + " minutes");
        System.out.println("Total Fare: $" + totalFare);
    }
    private double calculateFare(int usageInMinutes) {
        return BASE_FARE + (PER_MINUTE_FARE * usageInMinutes);
    }
    public String getBikeID() {
        return bikeIDplus;
    }
    public void setBikeID(String bikeIDplus) {
        this.bikeIDplus = bikeIDplus;

    }
    public int getBatteryLevel() {
        return batteryLevel;
    }
    public void setBatteryLevel(int batteryLevel) {
        if (batteryLevel >= 0 && batteryLevel <= 100) {
            this.batteryLevel = batteryLevel;
        } else {
            System.out.println("Battery level must be between 0 and 100!");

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
