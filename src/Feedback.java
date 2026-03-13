public class Feedback {

    private String firstName;
    private String lastName;
    private String email;
    private String completeFeedback;

    private String reviewID;
    private boolean longFeedback;

    public Feedback(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;

        this.email = email;
    }

   public void analyseFeedback(boolean isConcatenation, String s1, String s2, String s3, String s4, String s5) {
        if (isConcatenation) {
            this.completeFeedback = cFeedback(s1, s2, s3, s4, s5);
        } else {
            this.completeFeedback = cFeedbacker(s1, s2, s3, s4, s5);
        }

        checkFeedbackLength(this.completeFeedback);

        createReviewID(this.firstName, this.lastName, this.completeFeedback);
    }

    private String cFeedback(String s1, String s2, String s3, String s4, String s5) {
        return s1 + " " + s2 + " " + s3 + " " + s4 + " " + s5;
    }

    private String cFeedbacker(String s1, String s2, String s3, String s4, String s5) {
        StringBuilder sb = new StringBuilder();
        sb.append(s1);
        sb.append(" ");
        sb.append(s2);
        sb.append(" ");

        sb.append(s3);
        sb.append(" ");

        sb.append(s4);
        sb.append(" ");
        sb.append(s5);
        return sb.toString();
    }


    private boolean checkFeedbackLength(String feedback) {
        this.longFeedback = feedback.length() > 500;
        return this.longFeedback;
    }


    private void createReviewID(String fn, String ln, String feedback) {
        String part1 = (fn + ln).substring(2, 6).toUpperCase();
        
        String part2 = feedback.substring(10, 15).toLowerCase();
        String part3 = feedback.length() + "_";

        String part4 = String.valueOf(System.currentTimeMillis());

        this.reviewID = (part1 + part2 + part3 + part4).replace(" ", "");
    }

    @Override
    public String toString() {
        return "=== Feedback Details ===\n" +"Name: " + firstName + " " + lastName + "\n" +"Email: " + email + "\n" +"Feedback: " + completeFeedback + "\n" +"Long Feedback (>500): " + longFeedback + "\n" +
                "Review ID: " + reviewID + "\n";
    }
}