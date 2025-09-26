import java.util.Scanner;
import java.io.PrintStream;

public class main {
    private static int sum = 0; 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Use System.in to read input
        PrintStream u = System.out;
        
        u.print("Enter the number: ");
        int num = scanner.nextInt();
        
        // Define sum as a local variable in main
        for (int i = num; i < num + 3; i++) {
            sum += i * i;
        }
        
        u.println("The sum is: " + sum); // Use println directly
    }
}
