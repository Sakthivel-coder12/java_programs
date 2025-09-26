import java.util.Scanner;
public class demo {
    public static void main(String[] args)
    {

        Scanner ni = new Scanner(System.in);
        System.out.print("Enter the byte value:");
        byte bytevalue = ni.nextByte();
        System.out.println("The byte value is :" + bytevalue);

        
        System.out.print("Enter the short value:");
        short shortvalue = ni.nextShort();
        System.out.println("The short value is :" + shortvalue);

        
        System.out.print("Enter the int value:");
        int intvalue = ni.nextInt();
        System.out.println("The int value is :" + intvalue);

        
        System.out.print("Enter the double value:");
        double doublevalue = ni.nextDouble();
        System.out.println("The double value is :" + doublevalue);

        
        System.out.print("Enter the character value:");
        char charvalue = ni.next().charAt(0);
        System.out.println("The char value is :" + charvalue);

       
        System.out.print("Enter the boolean value:");
        boolean boolvalue = ni.nextBoolean();
        System.out.println("The bool value is :" + boolvalue);


        
        System.out.print("Enter the float value:");
        float floatvalue = ni.nextFloat();
        System.out.println("The float value is :" + floatvalue);

        
        System.out.print("Enter the long value:");
        long longvalue = ni.nextLong();
        System.out.println("The long value is :" + longvalue);

    }
}
