import java.util.Scanner;

public class gitfirst {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student score (0-100): ");
        int score = input.nextInt();

        // Validation: Check if the score is within a logical range
        if (score > 100 || score < 0) {
            System.out.println("Invalid score! Please enter a value between 0 and 100.");
        } 
        else {
            // Grading Logic
            if (score >= 90) {
                System.out.println("Grade: A+ (Top of the class!)");
            } else if (score >= 80) {
                System.out.println("Grade: A");
            } else if (score >= 70) {
                System.out.println("Grade: B");
            } else if (score >= 60) {
                System.out.println("Grade: C");
            } else if (score >= 50) {
                System.out.println("Grade: D");
            } else {
                System.out.println("Grade: F (Needs Improvement)");
            }
        }

        input.close();
    }
}
