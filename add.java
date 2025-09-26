import java.util.Scanner;
public class add {
    public static void main (String args[])
    {
        Scanner ni = new Scanner(System.in);
        System.out.print("Enter the number one:");
        int num1 = ni.nextInt();
        System.out.print("Enter the num2: ");
        int num2 = ni.nextInt();
        int sum = num1+num2;
        System.out.println("The sum of the number is :"  + sum);
    }
}
