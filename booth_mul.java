    import java.util.Scanner;
    class booth_mul
    {
        public static void main(String args[])
        {
        
            Scanner ni = new Scanner(System.in);
            System.out.println("Enter the number:" );
            int num = ni.nextInt();
            String num1 = Integer.toBinaryString(num);
            
            int num3 = num>>2;
            String shiftnum = Integer.toBinaryString(num3);
            System.out.println("Before right shift: "+num1);
            System.out.println("After right shift:" + shiftnum);
        }
    }