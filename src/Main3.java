public class Main3 {
    public static void main(String[] args) {

        String s1 = "The bike was good.";
        String s2 = "Battery lasted long.";
        String s3 = "App was easy to use.";
        String s4 = "Price is reasonable.";

        String s5 = "I will use it again.";

        Feedback feedback = new Feedback("John", "Doe", "john@example.com");

        feedback.analyseFeedback(true, s1, s2, s3, s4, s5);

        

        System.out.println(feedback);
    }
}