public class Main2 {
    public static void main(String[] args) {

        ERyder2 bike1 = new ERyder2("E001", 80, true, 56.2);
        bike1.printRideDetails(10);
        ERyder2 bike2 = new ERyder2("E002", 95, true, 23.8, "user_007", "9876543210");

        bike2.printRideDetails(15);
    }
    
}
