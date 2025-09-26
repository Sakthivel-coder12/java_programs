import java.util.Scanner;
public class palindrome 
{
    public static void main(String args[])
    {
        Scanner ni = new Scanner(System.in);
        System.out.print("Enter the string : ");
        String str = ni.next();
        String str1 = "";
        for (int i = str.length()-1;i>=0;i--)
        {
            str1 += str.charAt(i);
            
        }
        System.out.println(str1);
        if(str.equals(str1))
        {
            System.out.println("The given word " + str + " is palindrome:");
        }
        else
        {
            System.out.println("The given word " + str + " is not palindrome:");
        }
    }
}
