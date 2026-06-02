import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<Integer> grades = new ArrayList<>();
            
            System.out.println("=== Student Grade Tracker ===");
            System.out.print("Enter number of students: ");
            int n = sc.nextInt();
            
            // Input grades
            for (int i = 0; i < n; i++) {
                System.out.print("Enter grade for student " + (i + 1) + ": ");
                int grade = sc.nextInt();
                grades.add(grade);
            }
            
            // Calculate average, highest, lowest
            int sum = 0;
            int highest = grades.get(0);
            int lowest = grades.get(0);
            
            for (int g : grades) {
                sum += g;
                if (g > highest) highest = g;
                if (g < lowest) lowest = g;
            }
            
            double average = (double) sum / grades.size();
            
            // Display summary report
            System.out.println("\n=== Summary Report ===");
            System.out.println("Total Students: " + grades.size());
            System.out.println("Grades: " + grades);
            System.out.println("Average Score: " + average);
            System.out.println("Highest Score: " + highest);
            System.out.println("Lowest Score: " + lowest);
        }
    }
}
