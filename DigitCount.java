import java.util.Scanner;

public class DigitCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        scanner.close(); // Close the scanner

        // Convert number to string and count its length
        int digitCount = Integer.toString(Math.abs(num)).length(); // Handle negative numbers with Math.abs

        System.out.println("The number of digits in " + num + " is " + digitCount);
    }
}
