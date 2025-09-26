import  java.util.*;
public class odd_even 
{
    public static void main(String args[])
    {
        Scanner ni = new Scanner(System.in);
        System.out.print("Enter the number :");
        int num = ni.nextInt();
        if(num % 2 == 0)
        {
            System.out.println("The number " + num + "is an even number:");
        }
        else
        {
            System.out.println("The number"+ num +"is an odd number");
        }
    }    
}
