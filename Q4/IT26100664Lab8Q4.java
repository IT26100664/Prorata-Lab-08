import java.util.Scanner;

public class IT26100664Lab8Q4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] studentsArray = new int[8];
        int count = 0;

        // Input 8 valid Student IDs
        System.out.println("Enter Student IDs for 8 students (must be positive):");
        while (count < 8) {
            System.out.print("Enter Student ID " + (count + 1) + ": ");
            int id = scanner.nextInt();

            if (id <= 0) {
                System.out.println("Error: Student ID must be positive. Please try again.");
            } else {
                studentsArray[count] = id;
                count++;
            }
        }

        // Search for a specific ID
        System.out.print("\nEnter a Student ID to search: ");
        int searchId = scanner.nextInt();
        boolean found = false;

        for (int id : studentsArray) {
            if (id == searchId) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Student is Available");
        } else {
            System.out.println("Student is Not Available");
        }
    }
        
}