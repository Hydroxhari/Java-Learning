import java.util.*;

public class MarksCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            int english = readMark(scanner, "English");
            int math = readMark(scanner, "Math");
            int science = readMark(scanner, "Science");
            int tamil = readMark(scanner, "Tamil");
            int social = readMark(scanner, "Social");

            int total = english + math + science + tamil + social;
            double percentage = (total / 500.0) * 100;
            String grade = calculateGrade(percentage);

            System.out.println("\n----- RESULT -----");
            System.out.println("Total Marks: " + total);
            System.out.printf("Percentage: %.2f%%\n", percentage);
            System.out.println("Grade: " + grade);

        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter numbers only.");
        } finally {
            scanner.close();
            System.out.println("\nThank you for using the Marks Calculator.");
        }
    }

    // Method to read and validate marks
    private static int readMark(Scanner scanner, String subject) {
        System.out.print("Enter " + subject + " mark (0–100): ");
        int mark = scanner.nextInt();

        if (mark < 0 || mark > 100) {
            throw new InputMismatchException(subject + " mark must be between 0 and 100.");
        }
        return mark;
    }

    // Grade calculation based on percentage
    private static String calculateGrade(double percentage) {
        if (percentage >= 90) return "A";
        if (percentage >= 75) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 40) return "D";
        return "F";
    }
}
