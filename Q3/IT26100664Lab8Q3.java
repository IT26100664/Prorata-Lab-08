import java.util.Scanner;

public class IT26100664Lab8Q3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[6];
        int count = 0;

        System.out.println("Enter 6 positive numbers:");

        while (count < 6) {
            System.out.print("Enter number " + (count + 1) + ": ");
            int input = scanner.nextInt();

            if (input <= 0) {
                System.out.println("Error: Please Enter ONLY Positive Numbers.");
            } else {
                numbers[count] = input;
                count++;
            }
        }
        // Display the array contents
        System.out.println("\nArray Contents:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        // Find maximum
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("\nThe maximum number is Entered: " + max);
        
    }
}